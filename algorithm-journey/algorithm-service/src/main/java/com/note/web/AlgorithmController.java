package com.note.web;

import com.note.algorithm.AlgorithmEntry;
import com.note.algorithm.AlgorithmRegistry;
import com.note.algorithm.AlgorithmRunner;
import com.note.algorithm.RunRequest;
import com.note.algorithm.RunResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Locale;
import java.util.Map;

@RestController
@RequestMapping("/api/algorithms")
public class AlgorithmController {

    private final AlgorithmRegistry registry;
    private final AlgorithmRunner runner;

    public AlgorithmController(AlgorithmRegistry registry, AlgorithmRunner runner) {
        this.registry = registry;
        this.runner = runner;
    }

    /** 清单，支持按关键字过滤（包名或类名）。 */
    @GetMapping
    public Map<String, Object> list(@RequestParam(name = "q", required = false) String q) {
        String keyword = q == null ? "" : q.trim().toLowerCase(Locale.ROOT);
        List<Item> items = registry.all().stream()
                .filter(e -> keyword.isEmpty() || e.id().toLowerCase(Locale.ROOT).contains(keyword))
                .map(e -> new Item(e.id(), e.pkg(), e.name()))
                .toList();
        return Map.of("total", items.size(), "items", items);
    }

    /** 按包聚合，给前端做分类导航。 */
    @GetMapping("/packages")
    public List<Map<String, Object>> packages() {
        return registry.countByPackage().entrySet().stream()
                .map(e -> Map.<String, Object>of("pkg", e.getKey(), "count", e.getValue()))
                .toList();
    }

    /** 执行一个算法，返回它打印出来的全部文本。 */
    @PostMapping("/run")
    public RunResult run(@RequestBody RunRequest request) {
        if (request == null || request.id() == null || request.id().isBlank()) {
            throw new IllegalArgumentException("id 不能为空，例如 class034.A05Complexity");
        }
        return runner.run(request.id(), request.args(), request.input(), request.timeoutMs());
    }

    public record Item(String id, String pkg, String name) {
    }
}
