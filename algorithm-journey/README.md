# Note

个人笔记工程。当前承载的是 1500+ 个算法题的 Java 实现（原来是纯 IDEA 模块，每个类一个 `main`），
现在它同时是两样东西：

- **算法库**：`algorithm-core`，纯 Java、零框架依赖，那 785 个 `main` 照样能单独运行、能单测；
- **可调用服务**：`algorithm-service`，把每个 `main` 反射包装成 HTTP 接口。

新增算法不需要碰任何 Controller / 注册代码。工程叫 `note` 而不是 `algorithm-journey`，是因为后面
要加的模块不只有算法；模块名统一按 `<领域>-<类型>` 取，新领域直接加同级模块。

## 模块结构

```
note                         (pom, packaging=pom, 统一版本)   groupId: com.note
├── algorithm-core           jar  纯算法：A00tool、A01binarySystem … class205
├── algorithm-service        jar  Spring Boot 3.3 / JDK 17，HTTP 边界
├── frontend                 Vite + Vue 3，通过 /api 代理调服务
└── tools
    └── Generate-AlgorithmIndex.ps1   重新生成算法索引
```

> 仓库文件夹仍然叫 `algorithm-journey`，没跟着改：改目录名会让已打开的工程路径、IDE 配置、
> 以及在跑的进程命令行全部失效，收益低、风险高。
>
> 旧 `src/` 目录已经清空（`out/`、`.iml`、IDE 配置都删了），只留一个占位 README；确认不需要可以整个删掉。

`algorithm-core` 的 `pom.xml` 里 `dependencies` 是**故意留空的**：只要有人想往里加 Spring / Lombok
之类的依赖，就应该先问一句"这真的是算法模块的事吗"。算法和服务之间的耦合只有一条：
service 依赖 core 的 jar。

## 怎么跑

```bash
# 1. 构建（首次会拉 Spring Boot 依赖）
mvn clean package

# 2. 起服务（-Dfile.encoding=UTF-8 不能省：demo 里的 InputStreamReader 用平台字符集解码 stdin）
java -Dfile.encoding=UTF-8 -jar algorithm-service/target/algorithm-service.jar
#    或者：mvn -pl algorithm-service spring-boot:run

# 3. 起前端
cd frontend && npm install && npm run dev   # http://localhost:5173
```

Windows 上想直接看到控制台输出，双击仓库根的两个脚本即可（各自开一个窗口，标题就是服务名）：

- `start-service.cmd` → 8080，窗口标题 `note-service 8080`
- `start-frontend.cmd` → 5173，窗口标题 `note-frontend 5173`

停服务就是关掉窗口，或者 `taskkill /PID <pid> /F`（`Get-NetTCPConnection -LocalPort 8080` 能查到 pid）。

### 接口

| 方法 | 路径 | 说明 |
| --- | --- | --- |
| GET | `/api/algorithms?q=class034` | 算法清单，`q` 可按包名/类名过滤 |
| GET | `/api/algorithms/packages` | 按包聚合的计数，给前端做分类导航 |
| POST | `/api/algorithms/run` | 执行一个算法，返回它打印出来的全部文本 |
| GET | `/actuator/health` | 健康检查 |

```bash
# 不需要输入的 demo
curl -X POST http://localhost:8080/api/algorithms/run \
  -H "Content-Type: application/json" \
  -d "{\"id\":\"class001.A05Complexity\"}"

# 需要输入的 demo（仓库里 685 个类会读 System.in）
curl -X POST http://localhost:8080/api/algorithms/run \
  -H "Content-Type: application/json" \
  -d "{\"id\":\"class001.Code02_MaxCover\",\"input\":\"3\n1 5\n2 6\n8 10\n\"}"
```

返回：

```json
{ "id": "class001.Code02_MaxCover", "output": "2\n", "elapsedMs": 1, "timedOut": false, "error": null }
```

错误码：`404` 算法不存在、`400` 请求体不合法、`503` 并发额度已满。

## 它是怎么把 785 个 main 变成接口的

四道工序，都在 `algorithm-service` 里，算法代码一行没改：

1. **发现**：启动时读 `algorithm-core` 里的 `algorithm-index.txt`（构建期生成的候选名单），
   再额外扫一遍 class 目录（所以 IDE 里新加的类能立刻出现）。候选最终要用反射校验
   "真的有 `public static void main(String[])`" 才留下。
2. **执行**：`Method.invoke` 调用 `main`。
3. **取输入**：仓库里 685 个 demo 用 `BufferedReader` / `Scanner` 读 `System.in`，所以请求体带
   `input` 字段，按 UTF-8 编码塞进一个 `ByteArrayInputStream`。
4. **取输出**：刷题代码都是 `System.out.println` 出结果，所以启动时把 `System.out/err/in`
   换成 **按线程分流** 的代理流（`ThreadBoundConsole`）：执行线程读写自己的缓冲区，
   其他线程照常输出到控制台、读到 EOF。这是唯一需要反射 + 流拦截的地方。

### 新增一个算法

在 `algorithm-core` 里按老习惯新建类、写 `main` 就行：

```java
package class206;

public class A01MyNewProblem {
    public static void main(String[] args) {
        System.out.println("hello");
    }
}
```

- IDE / `mvn spring-boot:run`：重启服务即可看到（目录扫描会自动发现）；
- 打包部署前跑一次 `pwsh tools/Generate-AlgorithmIndex.ps1`，把索引更新掉。

## 已知边界

- **默认串行执行**（`algorithm.max-concurrency: 1`）。仓库里的刷题类大量使用 `static` 字段和全局缓存，
  并发调用会互相污染结果。确认某个类无状态后，再考虑调大。
- **超时无法强杀**：JDK 21 移除 `Thread.stop`，超时后只能中断并放弃那条线程（daemon）。
  死循环的类会一直占一个 CPU 核，`max-concurrency=1` 意味着它会把服务卡住——所以默认超时给到 3s，
  并且执行前会排队等待 2s 拿不到额度就直接 503。
- **没有输入就 EOF**：不传 `input` 时，读 `System.in` 的 demo 会立刻拿到 EOF（通常什么都不打印），
  不会再吊死 3 秒。
- **编码**：仓库里一部分 `.java` 是 GBK 编码，编译成 UTF-8 后这些文件里的中文字符串常量会乱码
  （纯逻辑和英文输出不受影响）。要彻底解决得把源码统一转 UTF-8，属于独立的一次清理。
- **索引里 939 条候选，实际注册 814 个入口 / 171 个包**。差异来自三类：
  1. 有 7 个文件的 `main` 写在内层类里（如 `class001.A01Sort$SmallSum`），生成器会把
     `Outer$Inner` 这种二进制名也作为候选抛出来，运行时校验后保留正确的那个；
  2. 同一个文件里写了多个 `main`（多个 demo），嵌套类形式的也能注册；
  3. 剩下的候选是 `Outer$Inner` 猜错或只是普通内部类，校验后被丢弃——不影响启动。
- 未捕获异常会被写进 `output`（含堆栈），同时 `error` 字段给出摘要，不会 500。
- **`System.out` 每轮重建**：`PrintStream` 内部带字符缓冲，一旦某次写入进过 trouble 状态就会永久
  静默丢弃后续内容（症状是"第一次调用有输出、之后全是空"）。所以 `AlgorithmRunner` 每轮执行前调用
  `ThreadBoundConsole.refresh()` 换一层新的包装流；真正的分流在 proxy 里，换外层不影响行为。

## 什么时候才需要 Spring Cloud

现在**故意没有**引入 Nacos / Gateway / OpenFeign，父 pom 里只把 `spring-cloud-dependencies` 的 BOM
和对齐好了（不引任何 starter），将来加模块不用再改版本。

判断标准不是"用了中间件"，而是：

- 需要独立伸缩（比如判题要沙箱、要 CPU 配额）；
- 需要独立发布节奏；
- 需要独立数据（用户、笔记）；
- 需要不同技术栈（Python 判题）。

算法服务自己要用 Redis / ES，加个 starter 就够了，另起服务只会多一跳网络和一套注册发现。

真要上，顺序是 Nacos（注册 + 配置）→ Gateway → OpenFeign / Sentinel。
届时新增模块的步骤固定为：父 pom 加 `<module>`、新模块 pom 继承父工程、`@EnableDiscoveryClient`、
在网关加一条路由。

## 迁移记录

| 项 | 之前 | 现在 |
| --- | --- | --- |
| 工程名 | `algorithm-journey` | `note`（`groupId: com.note`） |
| 构建 | 无 pom，IDEA 模块 + `out/` | Maven 多模块，`mvn package` |
| 源码位置 | `src/` 下 194 个包平铺 | `algorithm-core/src/main/java/`（包名未改） |
| 前端 | `src/frontend`（在 Java 源码树里） | 仓库根 `frontend/`，`node_modules` 已入 `.gitignore` |
| 对外能力 | 无 | REST + 前端页面 |

包名保持 `class001` / `A00tool` 这种历史形态没有重命名：改 1500 个文件的 `package` 行收益为零，
新代码放在 `com.note.*` 下即可。
