package class002;

import java.io.*;
import java.util.*;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.concurrent.locks.ReentrantLock;

/**
 * @Author: wlf
 * @Date: 2026/11/9 15:19
 * @Description:
 */
public class A06CollectionSolution {
    //TODO HashSet HashMap
    public static class HashSetAndHashMap {
        public static void main(String[] args) {
            // Integer、Long、Double、Float
            // Byte、Short、Character、Boolean
            // String等都有这个特征
            String str1 = new String("Hello");
            String str2 = new String("Hello");
            // false，因为不同的内存地址
            System.out.println(str1 == str2);
            // true，因为它们的值是相同的
            System.out.println(str1.equals(str2));

            HashSet<String> set = new HashSet<>();
            set.add(str1);
            System.out.println(set.contains("Hello"));
            System.out.println(set.contains(str2));
            set.add(str2);
            System.out.println(set.size());
            set.remove(str1);
            set.clear();
            System.out.println(set.isEmpty());

            System.out.println("===========");

            HashMap<String, String> map1 = new HashMap<>();
            map1.put(str1, "World");
            System.out.println(map1.containsKey("Hello"));
            System.out.println(map1.containsKey(str2));
            System.out.println(map1.get(str2));
            System.out.println(map1.get("你好") == null);
            map1.remove("Hello");
            System.out.println(map1.size());
            map1.clear();
            System.out.println(map1.isEmpty());

            System.out.println("===========");

            // 一般在笔试中，未必需要申请哈希表
            HashMap<Integer, Integer> map2 = new HashMap<>();
            map2.put(56, 7285);
            map2.put(34, 3671263);
            map2.put(17, 716311);
            map2.put(24, 1263161);
            // 上面的map2行为，可以被如下数组的行为替代
            int[] arr = new int[100];
            arr[56] = 7285;
            arr[34] = 3671263;
            arr[17] = 716311;
            arr[24] = 1263161;
            // 哈希表的增、删、改、查，都可以被数组替代，前提是key的范围是固定的、可控的
            System.out.println("在笔试场合中哈希表往往会被数组替代");

            System.out.println("===========");
            Student s1 = new Student(17, "张三");
            Student s2 = new Student(17, "张三");
            HashMap<Student, String> map3 = new HashMap<>();
            map3.put(s1, "这是张三");
            System.out.println(map3.containsKey(s1));
            System.out.println(map3.containsKey(s2));
            map3.put(s2, "这是另一个张三");
            System.out.println(map3.size());
            System.out.println(map3.get(s1));
            System.out.println(map3.get(s2));
        }

        public static class Student {
            public int age;
            public String name;

            public Student(int a, String b) {
                age = a;
                name = b;
            }
        }
    }

    //TODO TreeSet TreeMap
    public static class TreeSetAndTreeMap {

        public static void main(String[] args) {
            // 底层红黑树
            TreeMap<Integer, String> treeMap = new TreeMap<>();
            treeMap.put(5, "这是5");
            treeMap.put(7, "这是7");
            treeMap.put(1, "这是1");
            treeMap.put(2, "这是2");
            treeMap.put(3, "这是3");
            treeMap.put(4, "这是4");
            treeMap.put(8, "这是8");

            System.out.println(treeMap.containsKey(1));
            System.out.println(treeMap.containsKey(10));
            System.out.println(treeMap.get(4));
            treeMap.put(4, "张三是4");
            System.out.println(treeMap.get(4));

            treeMap.remove(4);
            System.out.println(treeMap.get(4) == null);

            System.out.println(treeMap.firstKey());
            System.out.println(treeMap.lastKey());
            // TreeMap中，所有的key，<= 4且最近的key是什么
            System.out.println(treeMap.floorKey(4));
            // TreeMap中，所有的key，>= 4且最近的key是什么
            System.out.println(treeMap.ceilingKey(4));

            System.out.println("========");

            TreeSet<Integer> set = new TreeSet<>();
            set.add(3);
            set.add(3);
            set.add(4);
            set.add(4);
            System.out.println("有序表大小 : " + set.size());
            while (!set.isEmpty()) {
                System.out.println(set.pollFirst());
                // System.out.println(set.pollLast());
            }

            // 堆，默认小根堆、如果要大根堆，定制比较器！
            PriorityQueue<Integer> heap1 = new PriorityQueue<>();
            heap1.add(3);
            heap1.add(3);
            heap1.add(4);
            heap1.add(4);
            System.out.println("堆大小 : " + heap1.size());
            while (!heap1.isEmpty()) {
                System.out.println(heap1.poll());
            }

            // 定制的大根堆，用比较器！
            PriorityQueue<Integer> heap2 = new PriorityQueue<>((a, b) -> b - a);
            heap2.add(3);
            heap2.add(3);
            heap2.add(4);
            heap2.add(4);
            System.out.println("堆大小 : " + heap2.size());
            while (!heap2.isEmpty()) {
                System.out.println(heap2.poll());
            }

        }

    }

    // TODO setAll功能的哈希表
    /*
     * setAll 不是一个"题目技巧"，而是"全局覆盖 + 局部保留"这个业务需求的 O(1) 实现方案。
     * 只要业务里有"一键重置所有人，但少数人例外"的需求，就会用到它。
     *
     * 模式：Default + Override
     *   - 大多数数据被同一个值覆盖
     *   - 少数数据有独立值，不能被覆盖
     * 实现：全局变量 + 时间戳比较
     * 效果：批量修改 O(1)，个别修改 O(1)
     *
     * 类似的"惰性更新"工程技巧：
     *   技巧                       场景
     *   setAll + 时间戳            本题，全局覆盖 + 个别修改
     *   MVCC（多版本并发控制）     数据库事务，不锁旧数据，新事务看新版本
     *   COW（写时复制）            CopyOnWriteArrayList，读时不复制，写时才复制
     *   版本向量（Vector Clock）   分布式系统判断因果关系
     *   脏标记（Dirty Flag）       前端渲染，标记脏组件，帧结束统一刷新
     * 它们的核心思想都是一样的：能不做的事先不做，等到真正需要时再算。
     */
    public static class SetAllHashMap {

        public static HashMap<Integer, int[]> map = new HashMap<>();
        public static int setAllValue;
        public static int setAllTime;
        public static int cnt;

        public static void put(int k, int v) {
            if (map.containsKey(k)) {
                int[] value = map.get(k);
                value[0] = v;
                value[1] = cnt++;
            } else {
                map.put(k, new int[]{v, cnt++});
            }
        }

        public static void setAll(int v) {
            setAllValue = v;
            setAllTime = cnt++;
        }

        public static int get(int k) {
            if (!map.containsKey(k)) {
                return -1;
            }
            int[] value = map.get(k);
            if (value[1] > setAllTime) {
                return value[0];
            } else {
                return setAllValue;
            }
        }

        public static int n, op, a, b;

        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            StreamTokenizer in = new StreamTokenizer(br);
            PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
            while (in.nextToken() != StreamTokenizer.TT_EOF) {
                map.clear();
                setAllValue = 0;
                setAllTime = -1;
                cnt = 0;
                n = (int) in.nval;
                for (int i = 0; i < n; i++) {
                    in.nextToken();
                    op = (int) in.nval;
                    if (op == 1) {
                        in.nextToken();
                        a = (int) in.nval;
                        in.nextToken();
                        b = (int) in.nval;
                        put(a, b);
                    } else if (op == 2) {
                        in.nextToken();
                        a = (int) in.nval;
                        out.println(get(a));
                    } else {
                        in.nextToken();
                        a = (int) in.nval;
                        setAll(a);
                    }
                }
            }
            out.flush();
            out.close();
            br.close();
        }

    }

    // TODO 插入、删除和获取随机元素O(1)时间的结构
    public class InsertDeleteRandom {

        class RandomizedSet {

            public HashMap<Integer, Integer> map;

            public ArrayList<Integer> arr;

            public RandomizedSet() {
                map = new HashMap<>();
                arr = new ArrayList<>();
            }

            public boolean insert(int val) {
                if (map.containsKey(val)) {
                    return false;
                }
                map.put(val, arr.size());
                arr.add(val);
                return true;
            }

            public boolean remove(int val) {
                if (!map.containsKey(val)) {
                    return false;
                }
                int valIndex = map.get(val);
                int endValue = arr.get(arr.size() - 1);
                map.put(endValue, valIndex);
                arr.set(valIndex, endValue);
                map.remove(val);
                arr.remove(arr.size() - 1);
                return true;
            }

            public int getRandom() {
                return arr.get((int) (Math.random() * arr.size()));
            }

        }

    }

    // TODO 插入、删除和获取随机元素O(1)时间且允许有重复数字的结构
    public class InsertDeleteRandomDuplicatesAllowed {

        class RandomizedCollection {

            public HashMap<Integer, HashSet<Integer>> map;

            public ArrayList<Integer> arr;

            public RandomizedCollection() {
                map = new HashMap<>();
                arr = new ArrayList<>();
            }

            public boolean insert(int val) {
                arr.add(val);
                HashSet<Integer> set = map.getOrDefault(val, new HashSet<Integer>());
                set.add(arr.size() - 1);
                map.put(val, set);
                return set.size() == 1;
            }

            public boolean remove(int val) {
                if (!map.containsKey(val)) {
                    return false;
                }
                HashSet<Integer> valSet = map.get(val);
                int valAnyIndex = valSet.iterator().next();
                int endValue = arr.get(arr.size() - 1);
                if (val == endValue) {
                    valSet.remove(arr.size() - 1);
                } else {
                    HashSet<Integer> endValueSet = map.get(endValue);
                    endValueSet.add(valAnyIndex);
                    arr.set(valAnyIndex, endValue);
                    endValueSet.remove(arr.size() - 1);
                    valSet.remove(valAnyIndex);
                }
                arr.remove(arr.size() - 1);
                if (valSet.isEmpty()) {
                    map.remove(val);
                }
                return true;
            }

            public int getRandom() {
                return arr.get((int) (Math.random() * arr.size()));
            }
        }

    }

    //  TODO 最近最少访问
    // 实现LRU结构 [表情] 优点：适合访问有时间局部性的场景 [表情] 缺点：**缓存污染问题**
    // 例子：一次性批量访问一批冷门数据，会把热点数据挤出去；这批冷门只用一次，之后热点就丢了。
    //import com.github.benmanes.caffeine.cache.Cache;
    //import com.github.benmanes.caffeine.cache.Caffeine;
    public class LRU {
        static class DoubleNode {
            public int key;
            public int val;
            public DoubleNode last;
            public DoubleNode next;

            public DoubleNode(int k, int v) {
                key = k;
                val = v;
            }
        }

        static class DoubleList {
            private DoubleNode head;
            private DoubleNode tail;

            public DoubleList() {
                head = null;
                tail = null;
            }

            public void addNode(DoubleNode newNode) {
                if (newNode == null) {
                    return;
                }
                if (head == null) {
                    head = newNode;
                    tail = newNode;
                } else {
                    tail.next = newNode;
                    newNode.last = tail;
                    tail = newNode;
                }
            }

            public void moveNodeToTail(DoubleNode node) {
                if (tail == node) {
                    return;
                }
                if (head == node) {
                    head = node.next;
                    head.last = null;
                } else {
                    node.last.next = node.next;
                    node.next.last = node.last;
                }
                node.last = tail;
                node.next = null;
                tail.next = node;
                tail = node;
            }

            public DoubleNode removeHead() {
                if (head == null) {
                    return null;
                }
                DoubleNode ans = head;
                if (head == tail) {
                    head = null;
                    tail = null;
                } else {
                    head = ans.next;
                    ans.next = null;
                    head.last = null;
                }
                return ans;
            }

        }

        // 测试链接 : https://leetcode.cn/problems/lru-cache/
        static class LRUCache {

            private HashMap<Integer, DoubleNode> keyNodeMap;
            private DoubleList nodeList;
            private final int capacity;

            public LRUCache(int cap) {
                keyNodeMap = new HashMap<>();
                nodeList = new DoubleList();
                capacity = cap;
            }

            public int get(int key) {
                if (keyNodeMap.containsKey(key)) {
                    DoubleNode ans = keyNodeMap.get(key);
                    nodeList.moveNodeToTail(ans);
                    return ans.val;
                }
                return -1;
            }

            public void put(int key, int value) {
                if (keyNodeMap.containsKey(key)) {
                    DoubleNode node = keyNodeMap.get(key);
                    node.val = value;
                    nodeList.moveNodeToTail(node);
                } else {
                    if (keyNodeMap.size() == capacity) {
                        DoubleNode removed = nodeList.removeHead();
                        if (removed != null) {
                            keyNodeMap.remove(removed.key);
                        }
                    }
                    DoubleNode newNode = new DoubleNode(key, value);
                    keyNodeMap.put(key, newNode);
                    nodeList.addNode(newNode);
                }
            }

        }

        // 线程安全
        // TODO方案一：全局 synchronized  LRU 的 get 不是纯读操作！它要把节点移到尾部，get 也是写操作。这直接影响方案选择。
        /*
         * 优点 | 缺点
         * 代码改动最小，加个 synchronized 就行 | 所有操作串行，并发度 = 1
         * 绝对安全，不会出错 | 高并发场景性能差
         */
        static class SafeLRU1 {
            private final HashMap<Integer, DoubleNode> map;
            private final DoubleList list;
            private final int capacity;

            public SafeLRU1(int cap) {
                map = new HashMap<>();
                list = new DoubleList();
                capacity = cap;
            }

            public synchronized int get(int key) {
                if (map.containsKey(key)) {
                    DoubleNode node = map.get(key);
                    list.moveNodeToTail(node);
                    return node.val;
                }
                return -1;
            }

            public synchronized void put(int key, int value) {
                if (map.containsKey(key)) {
                    DoubleNode node = map.get(key);
                    node.val = value;
                    list.moveNodeToTail(node);
                } else {
                    if (map.size() == capacity) {
                        DoubleNode removed = list.removeHead();
                        if (removed != null) {
                            map.remove(removed.key);
                        }
                    }
                    DoubleNode node = new DoubleNode(key, value);
                    map.put(key, node);
                    list.addNode(node);
                }
            }
        }

        // TODO 方案二：ReadWriteLock（看似合理，实则无收益）
        /*
         * 优点 | 缺点
         * 框架预留读写并发的扩展性 | LRU 的 get 必须加写锁（要移到尾部）
         * —— | 实际与 synchronized 一样全部互斥，代码更复杂、性能更差
         *
         * 结论：LRU 场景下 ReadWriteLock 没有意义，除非改成"get 不移动节点"的变体。
         */

        static class SafeLRU2 {
            private final HashMap<Integer, DoubleNode> map;
            private final DoubleList list;
            private final int capacity;
            private final ReentrantReadWriteLock rwLock = new ReentrantReadWriteLock();

            public SafeLRU2(int cap) {
                map = new HashMap<>();
                list = new DoubleList();
                capacity = cap;
            }

            public int get(int key) {
                // [表情] 不能用 readLock！get 会 moveNodeToTail，是写操作！
                rwLock.writeLock().lock();
                try {
                    if (map.containsKey(key)) {
                        DoubleNode node = map.get(key);
                        list.moveNodeToTail(node);
                        return node.val;
                    }
                    return -1;
                } finally {
                    rwLock.writeLock().unlock();
                }
            }

            public void put(int key, int value) {
                rwLock.writeLock().lock();
                try {
                    if (map.containsKey(key)) {
                        DoubleNode node = map.get(key);
                        node.val = value;
                        list.moveNodeToTail(node);
                    } else {
                        if (map.size() == capacity) {
                            DoubleNode removed = list.removeHead();
                            if (removed != null) {
                                map.remove(removed.key);
                            }
                        }
                        DoubleNode node = new DoubleNode(key, value);
                        map.put(key, node);
                        list.addNode(node);
                    }
                } finally {
                    rwLock.writeLock().unlock();
                }
            }
        }

        // 方案三：分段锁 LRU（类似 ConcurrentHashMap）
        /*
         * 工作原理：按 key 取模把数据分到 N 个 Segment，每个 Segment 有独立的锁和 LRU。
         * 不同 segment 的操作互不阻塞 -> 并发度提升约 N 倍
         *
         * 优点 | 缺点
         * 并发度高，接近 N 倍加速 | 淘汰变成"每段独立 LRU"，全局不再精确
         * 实现不算太复杂 | 容量控制是近似的（总容量 != 精确值）
         * 不同 key 大概率不冲突 | 跨段操作（如清空）需要持有所有锁
         *
         * 适用场景：高并发读多写少，不要求全局精确 LRU。
         */
        static class SafeLRU3 {

            private static class Segment {
                final HashMap<Integer, DoubleNode> map;
                final DoubleList list;
                final int capacity;
                final ReentrantLock lock = new ReentrantLock();

                Segment(int cap) {
                    map = new HashMap<>();
                    list = new DoubleList();
                    capacity = cap;
                }

                int get(int key) {
                    lock.lock();
                    try {
                        if (map.containsKey(key)) {
                            DoubleNode node = map.get(key);
                            list.moveNodeToTail(node);
                            return node.val;
                        }
                        return -1;
                    } finally {
                        lock.unlock();
                    }
                }

                void put(int key, int value) {
                    lock.lock();
                    try {
                        if (map.containsKey(key)) {
                            DoubleNode node = map.get(key);
                            node.val = value;
                            list.moveNodeToTail(node);
                        } else {
                            if (map.size() == capacity) {
                                DoubleNode removed = list.removeHead();
                                if (removed != null) {
                                    map.remove(removed.key);
                                }
                            }
                            DoubleNode node = new DoubleNode(key, value);
                            map.put(key, node);
                            list.addNode(node);
                        }
                    } finally {
                        lock.unlock();
                    }
                }
            }

            private final Segment[] segments;
            private final int segmentCount;

            public SafeLRU3(int totalCapacity, int segments) {
                this.segmentCount = segments;
                this.segments = new Segment[segments];
                int capPerSeg = Math.max(1, totalCapacity / segments);
                for (int i = 0; i < segments; i++) {
                    this.segments[i] = new Segment(capPerSeg);
                }
            }

            private Segment segmentOf(int key) {
                return segments[Math.abs(key % segmentCount)];
            }

            public int get(int key) {
                return segmentOf(key).get(key);
            }

            public void put(int key, int value) {
                segmentOf(key).put(key, value);
            }
        }

        // TODO 方案四：LinkedHashMap + synchronized（工程最简）
        /*
         * 优点 | 缺点
         * 代码最短，不容易出 bug | 和方案一一样是全局锁
         * 依赖 JDK 实现，久经考验 | 不能自定义淘汰策略细节
         * 面试时间紧时推荐 | 并发度 = 1
         */
        static class SafeLRU4 {
            private final LinkedHashMap<Integer, Integer> cache;

            public SafeLRU4(int capacity) {
                cache = new LinkedHashMap<>(capacity, 0.75f, true) {
                    @Override
                    protected boolean removeEldestEntry(Map.Entry<Integer, Integer> eldest) {
                        return size() > capacity;
                    }
                };
            }

            public synchronized int get(int key) {
                return cache.getOrDefault(key, -1);
            }

            public synchronized void put(int key, int value) {
                cache.put(key, value);
            }
        }

        // TODO 方案五：Caffeine（生产首选）
        /*
         * 为什么快：传统 get 要加锁移动节点；Caffeine get 只写 RingBuffer（无锁），后台异步更新淘汰队列，读取路径无锁。
         *
         * 优点 | 缺点
         * 读路径近乎无锁，吞吐量极高 | 引入第三方依赖
         * 支持过期、权重、异步加载 | 淘汰是 W-TinyLFU（近似 LRU，非精确）
         * 久经生产考验（Spring 默认） | 面试手写题不适用
         *
         * 方案对比：
         * (1) synchronized | 并发度1 | 精确LRU | 低并发快速修复
         * (2) ReadWriteLock | 并发度1 | 精确LRU | 不推荐，无收益
         * (3) 分段锁 | 并发度N | 段内精确全局近似 | 高并发可接受近似淘汰
         * (4) LinkedHashMap+sync | 并发度1 | 精确LRU | 工程快速上线
         * (5) Caffeine | 极高(无锁读) | W-TinyLFU | 生产首选
         *
         * 选型：面试手写(1)(4)；高并发精确(3)；高并发不要求精确(5)。
         */

	/*static class SafeLRU5 {
		private final Cache<Integer, Integer> cache;

		public SafeLRU5(int capacity) {
			cache = Caffeine.newBuilder()
					.maximumSize(capacity)
					.expireAfterWrite(30, TimeUnit.MINUTES)  // 可选
					.build();
		}

		public int get(int key) {
			Integer val = cache.getIfPresent(key);
			return val == null ? -1 : val;
		}

		public void put(int key, int value) {
			cache.put(key, value);
		}
	}*/

    }

    // TODO 快速获得数据流的中位数的结构
    class MedianFinder {

        private PriorityQueue<Integer> maxHeap;

        private PriorityQueue<Integer> minHeap;

        public MedianFinder() {
            maxHeap = new PriorityQueue<>((a, b) -> b - a);
            minHeap = new PriorityQueue<>((a, b) -> a - b);
        }

        public void addNum(int num) {
            if (maxHeap.isEmpty() || maxHeap.peek() >= num) {
                maxHeap.add(num);
            } else {
                minHeap.add(num);
            }
            balance();
        }

        public double findMedian() {
            if (maxHeap.size() == minHeap.size()) {
                return (double) (maxHeap.peek() + minHeap.peek()) / 2;
            } else {
                return maxHeap.size() > minHeap.size() ? maxHeap.peek() : minHeap.peek();
            }
        }

        private void balance() {
            if (Math.abs(maxHeap.size() - minHeap.size()) == 2) {
                if (maxHeap.size() > minHeap.size()) {
                    minHeap.add(maxHeap.poll());
                } else {
                    maxHeap.add(minHeap.poll());
                }
            }
        }

    }

    // TODO 最大频率栈
    class FreqStack {

        // 出现的最大次数
        private int topTimes;
        // 每层节点
        private HashMap<Integer, ArrayList<Integer>> cntValues = new HashMap<>();
        // 每一个数出现了几次
        private HashMap<Integer, Integer> valueTimes = new HashMap<>();

        public void push(int val) {
            valueTimes.put(val, valueTimes.getOrDefault(val, 0) + 1);
            int curTopTimes = valueTimes.get(val);
            if (!cntValues.containsKey(curTopTimes)) {
                cntValues.put(curTopTimes, new ArrayList<>());
            }
            ArrayList<Integer> curTimeValues = cntValues.get(curTopTimes);
            curTimeValues.add(val);
            topTimes = Math.max(topTimes, curTopTimes);
        }

        public int pop() {
            ArrayList<Integer> topTimeValues = cntValues.get(topTimes);
            int ans = topTimeValues.remove(topTimeValues.size() - 1);
            if (topTimeValues.size() == 0) {
                cntValues.remove(topTimes--);
            }
            int times = valueTimes.get(ans);
            if (times == 1) {
                valueTimes.remove(ans);
            } else {
                valueTimes.put(ans, times - 1);
            }
            return ans;
        }
    }

    // TODO hard 全O(1)的数据结构
    public class AllO1 {

        class AllOne {

            class Bucket {
                public HashSet<String> set;
                public int cnt;
                public Bucket last;
                public Bucket next;

                public Bucket(String s, int c) {
                    set = new HashSet<>();
                    set.add(s);
                    cnt = c;
                }
            }

            private void insert(Bucket cur, Bucket pos) {
                cur.next.last = pos;
                pos.next = cur.next;
                cur.next = pos;
                pos.last = cur;
            }

            private void remove(Bucket cur) {
                cur.last.next = cur.next;
                cur.next.last = cur.last;
            }

            Bucket head;

            Bucket tail;

            HashMap<String, Bucket> map;

            public AllOne() {
                head = new Bucket("", 0);
                tail = new Bucket("", Integer.MAX_VALUE);
                head.next = tail;
                tail.last = head;
                map = new HashMap<>();
            }

            public void inc(String key) {
                if (!map.containsKey(key)) {
                    if (head.next.cnt == 1) {
                        map.put(key, head.next);
                        head.next.set.add(key);
                    } else {
                        Bucket newBucket = new Bucket(key, 1);
                        map.put(key, newBucket);
                        insert(head, newBucket);
                    }
                } else {
                    Bucket bucket = map.get(key);
                    if (bucket.next.cnt == bucket.cnt + 1) {
                        map.put(key, bucket.next);
                        bucket.next.set.add(key);
                    } else {
                        Bucket newBucket = new Bucket(key, bucket.cnt + 1);
                        map.put(key, newBucket);
                        insert(bucket, newBucket);
                    }
                    bucket.set.remove(key);
                    if (bucket.set.isEmpty()) {
                        remove(bucket);
                    }
                }
            }

            public void dec(String key) {
                Bucket bucket = map.get(key);
                if (bucket.cnt == 1) {
                    map.remove(key);
                } else {
                    if (bucket.last.cnt == bucket.cnt - 1) {
                        map.put(key, bucket.last);
                        bucket.last.set.add(key);
                    } else {
                        Bucket newBucket = new Bucket(key, bucket.cnt - 1);
                        map.put(key, newBucket);
                        insert(bucket.last, newBucket);
                    }
                }
                bucket.set.remove(key);
                if (bucket.set.isEmpty()) {
                    remove(bucket);
                }
            }

            public String getMaxKey() {
                return tail.last.set.iterator().next();
            }

            public String getMinKey() {
                return head.next.set.iterator().next();
            }

        }

    }

}
