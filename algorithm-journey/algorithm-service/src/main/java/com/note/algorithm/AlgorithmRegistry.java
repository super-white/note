package com.note.algorithm;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.TreeMap;
import java.util.regex.Pattern;

/**
 * 算法注册表。
 *
 * <p>数据来源有两处，合并后统一用反射校验：
 * <ol>
 *   <li><b>algorithm-core 里的 /algorithm-index.txt</b>：构建期生成，打包成 fat jar 后依然可靠；</li>
 *   <li><b>开发期目录扫描</b>：IDE / mvn spring-boot:run 时新增的类不用重跑索引脚本也能立刻出现。</li>
 * </ol>
 * 索引只是候选名单，最终以"真的存在 public static void main(String[])"为准，
 * 所以名单过期只影响发现，不会造成启动失败。
 */
@Component
public class AlgorithmRegistry {

    private static final Logger log = LoggerFactory.getLogger(AlgorithmRegistry.class);
    private static final String INDEX_RESOURCE = "/algorithm-index.txt";

    private final Map<String, AlgorithmEntry> entries = new TreeMap<>();
    private final Map<String, Method> mains = new HashMap<>();
    private final Pattern scanPattern;

    public AlgorithmRegistry(@Value("${algorithm.scan-pattern:}") String scanPattern) {
        this.scanPattern = (scanPattern == null || scanPattern.isBlank()) ? null : Pattern.compile(scanPattern);
        loadFromIndex();
        loadFromClassDirectories();
        resolveMainMethods();
        log.info("算法注册完成：{} 个可执行入口 / {} 个包", mains.size(), countByPackage().size());
    }

    public Collection<AlgorithmEntry> all() {
        return List.copyOf(entries.values());
    }

    public AlgorithmEntry find(String id) {
        return entries.get(id);
    }

    public Method mainMethod(String id) {
        Method m = mains.get(id);
        if (m == null) {
            throw new NoSuchElementException("没有这个算法入口：" + id);
        }
        return m;
    }

    public Map<String, Integer> countByPackage() {
        Map<String, Integer> byPackage = new TreeMap<>();
        for (AlgorithmEntry e : entries.values()) {
            byPackage.merge(e.pkg(), 1, Integer::sum);
        }
        return byPackage;
    }

    // ---------------------------------------------------------------- 加载

    private void loadFromIndex() {
        try (InputStream in = AlgorithmRegistry.class.getResourceAsStream(INDEX_RESOURCE)) {
            if (in == null) {
                log.warn("没有找到 {}，只能依赖目录扫描", INDEX_RESOURCE);
                return;
            }
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String fqn = line.trim();
                    if (!fqn.isEmpty() && !fqn.startsWith("#")) {
                        entries.putIfAbsent(fqn, AlgorithmEntry.ofFullName(fqn));
                    }
                }
            }
        } catch (Exception e) {
            log.warn("读取算法索引失败，改为只扫描目录：{}", e.toString());
        }
    }

    private void loadFromClassDirectories() {
        if (scanPattern == null) {
            return;
        }
        try {
            Enumeration<URL> roots = Thread.currentThread().getContextClassLoader().getResources("");
            while (roots.hasMoreElements()) {
                URL url = roots.nextElement();
                if (!"file".equals(url.getProtocol())) {
                    continue; // jar 里的类由索引文件负责，这里只管解压目录
                }
                walk(new File(url.toURI()), "", 0);
            }
        } catch (Exception e) {
            log.debug("目录扫描跳过：{}", e.toString());
        }
    }

    private void walk(File dir, String prefix, int depth) {
        if (depth > 8) {
            return;
        }
        File[] files = dir.listFiles();
        if (files == null) {
            return;
        }
        for (File f : files) {
            if (f.isDirectory()) {
                walk(f, prefix + f.getName() + ".", depth + 1);
            } else if (f.getName().endsWith(".class")) {
                String fqn = prefix + f.getName().substring(0, f.getName().length() - ".class".length());
                if (!fqn.contains("$") && scanPattern.matcher(fqn).matches()) {
                    entries.putIfAbsent(fqn, AlgorithmEntry.ofFullName(fqn));
                }
            }
        }
    }

    /** 只保留真有 main 方法的类，顺便把 Method 缓存下来。 */
    private void resolveMainMethods() {
        ClassLoader cl = Thread.currentThread().getContextClassLoader();
        List<String> rejected = new ArrayList<>();
        for (String fqn : new ArrayList<>(entries.keySet())) {
            try {
                Class<?> type = Class.forName(fqn, false, cl);
                Method main = type.getDeclaredMethod("main", String[].class);
                int mod = main.getModifiers();
                if (!Modifier.isStatic(mod) || !Modifier.isPublic(mod) || main.getReturnType() != void.class) {
                    rejected.add(fqn);
                    continue;
                }
                main.setAccessible(true);
                mains.put(fqn, main);
            } catch (Throwable t) {
                rejected.add(fqn);
            }
        }
        entries.keySet().retainAll(mains.keySet());
        if (!rejected.isEmpty()) {
            log.debug("索引里 {} 个条目不满足 main 签名，已忽略，例如 {}", rejected.size(),
                    rejected.subList(0, Math.min(3, rejected.size())));
        }
    }

    /** 供测试或运维排查用。 */
    public List<String> packageNames() {
        return Collections.unmodifiableList(new ArrayList<>(countByPackage().keySet()));
    }
}
