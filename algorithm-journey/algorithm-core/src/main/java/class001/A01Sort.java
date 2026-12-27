package class001;

import java.io.*;
import java.util.*;

/**
 * @Author: wlf
 * @Date: 2026/11/5 10:55
 * @Description:
 */
public class A01Sort {
    // TODO 归并 递归版
    public static void mergeSortRecursion(int[] arr, int l, int r) {
        if (l == r) return;
        int m = l + ((r - l) >> 1);
        mergeSortRecursion(arr, l, m);
        mergeSortRecursion(arr, m + 1, r);
        mergeRecursion(arr, l, m, r);
    }

    public static void mergeRecursion(int[] arr, int l, int m, int r) {
        int[] help = new int[arr.length];
        int i = l;
        int a = l;
        int b = m + 1;
        while (a <= m && b <= r) {
            help[i++] = arr[a] <= arr[b] ? arr[a++] : arr[b++];
        }
        // 左侧指针、右侧指针，必有一个越界、另一个不越界
        while (a <= m) {
            help[i++] = arr[a++];
        }
        while (b <= r) {
            help[i++] = arr[b++];
        }
        for (i = l; i <= r; i++) {
            arr[i] = help[i];
        }
    }

    // TODO归并 迭代版
    public static void mergeSort(int[] arr) {
        int n = arr.length;
        int[] help = new int[n];
        for (int step = 1; step < n; step <<= 1) {
            int l = 0, m = 1, r = 1;
            while (l < n) {
                m = l + step - 1;
                if (m + 1 >= n) break;
                r = Math.min(n - 1, l + 2 * step - 1);
                merge(arr, l, m, r, help);
                l = r + 1;
            }
        }
    }

    public static void merge(int[] arr, int l, int m, int r, int[] help) {
        int p0 = l;
        int p1 = m + 1;
        int i = 0;
        while (p0 <= m && p1 <= r) {
            help[i++] = arr[p0] <= arr[p1] ? arr[p0++] : arr[p1++];
        }
        while (p0 <= m) {
            help[i++] = arr[p0++];
        }
        while (p1 <= r) {
            help[i++] = arr[p1++];
        }
        i = 0;
        p0 = l;
        while (i <= r - l) {
            arr[p0++] = help[i++];
        }
    }

    // TODO 快排
    public static int left;
    public static int right;

    public static void quickSort(int[] arr) {
        qSort(arr, 0, arr.length - 1);
    }

    public static void qSort(int[] arr, int l, int r) {
        if (l >= r) return;
        int pivot = arr[l + (int) (Math.random() * (r - l + 1))];
        partition(arr, l, r, pivot);
        int pre = left;
        int last = right;
        qSort(arr, l, pre - 1);
        qSort(arr, last + 1, r);
    }

    public static void partition(int[] arr, int l, int r, int pivot) {
        left = l;
        right = r;
        int i = left;
        while (i <= right) {
            if (arr[i] == pivot) {
                i++;
            } else if (arr[i] < pivot) {
                swap(arr, i++, left++);
            } else {
                swap(arr, right--, i);
            }
        }

    }

    // TODO 随机快速排序经典版(不推荐)
    // 甚至在洛谷上测试因为递归开太多层会爆栈导致出错
    public static int MAXN = 100001;
    public static int[] arr = new int[MAXN];
    public static void quickSort1(int l, int r) {
        // l == r，只有一个数
        // l > r，范围不存在，不用管
        if (l >= r) {
            return;
        }
        // 随机这一下，常数时间比较大
        // 但只有这一下随机，才能在概率上把快速排序的时间复杂度收敛到O(n * logn)
        // l......r 随机选一个位置，x这个值，做划分
        int x = arr[l + (int) (Math.random() * (r - l + 1))];
        int mid = partition1(l, r, x);
        quickSort1(l, mid - 1);
        quickSort1(mid + 1, r);
    }

    // 已知arr[l....r]范围上一定有x这个值
    // 划分数组 <=x放左边，>x放右边
    // 并且确保划分完成后<=x区域的最后一个数字是x
    public static int partition1(int l, int r, int x) {
        // a : arr[l....a-1]范围是<=x的区域
        // xi : 记录在<=x的区域上任何一个x的位置，哪一个都可以
        int a = l, xi = 0;
        for (int i = l; i <= r; i++) {
            if (arr[i] <= x) {
                swap(arr, a, i);
                if (arr[a] == x) {
                    xi = a;
                }
                a++;
            }
        }
        swap(arr, xi, a - 1);
        return a - 1;
    }

    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // TODO 堆排
    // 从顶到底建立大根堆，O(n * logn)
    // 依次弹出堆内最大值并排好序，O(n * logn)
    // 整体时间复杂度O(n * logn)
    public static void heapSort1(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            heapInsert(arr,i);
        }
        int size = n;
        while (size > 1) {
            swap(arr,0, --size);
            heapify(arr,0, size);
        }
    }

    // 从底到顶建立大根堆，O(n)  这个好
    // 依次弹出堆内最大值并排好序，O(n * logn)
    // 整体时间复杂度O(n * logn)
    public static void heapSort2(int[] arr) {
        int n = arr.length;
        for (int i = n - 1; i >= 0; i--) {
            heapify(arr,i, n);
        }
        int size = n;
        while (size > 1) {
            swap(arr,0, --size);
            heapify(arr,0, size);
        }
    }

    public static void heapSort(int[] arr) {
        int n = arr.length;
        int i = n - 1;
        while (i >= 0) {
            heapify(arr, i--, n);
        }
        int j = n - 1;
        while (j > 0) {
            swap(arr, 0, j--);
            heapify(arr, 0, j);
        }
    }

    public static void heapify(int[] arr, int i, int n) {
        int l = i * 2 + 1;
        while (l < n) {
            int best = l + 1 < n && arr[l + 1] > arr[l] ? l + 1 : l;
            best = arr[i] > arr[best] ? i : best;
            if (best == i) {
                break;
            }
            swap(arr, i, best);
            i = best;
            l = i * 2 + 1;
        }
    }

    public static void heapInsert(int[] nums, int i) {
        while (nums[i] > nums[(i - 1) / 2]) {
            swap(nums, i, (i - 1) / 2);
            i = (i - 1) / 2;
        }
    }

    // TODO 选择排序
    public static void selectSort(int[] arr) {
        if (arr == null || arr.length < 2) return;
        int n = arr.length;
        for (int minIndex = 0, i = 0; i < n; i++) {
            minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            swap(arr, i, minIndex);
        }
    }

    // TODO 冒泡排序
    public static void bubbleSort(int[] arr) {
        if (arr == null || arr.length < 2) return;
        int n = arr.length;
        for (int end = n - 1; end > 0; end--) {
            for (int i = 0; i <= end - 1; i++) {
                if (arr[i] > arr[i + 1]) {
                    swap(arr, i, i + 1);
                }
            }
        }
    }

    // TODO 插入排序
    public static void insertionSort(int[] arr) {
        if (arr == null || arr.length < 2) return;
        int n = arr.length;
        for (int j = 1; j < n; j++) {
            for (int i = j; i > 0 && arr[i] < arr[i - 1]; i--) {
                swap(arr, i, i - 1);
            }
        }
    }

    // TODO 基数排序
    public class RadixSort {

        // 可以设置进制，不一定10进制，随你设置
        public static int BASE = 10;

        public static int MAXN = 50001;

        public static int[] help = new int[MAXN];

        public static int[] cnts = new int[BASE];

        public static int[] sortArray(int[] arr) {
            if (arr.length > 1) {
                // 如果会溢出，那么要改用long类型数组来排序
                int n = arr.length;
                // 找到数组中的最小值
                int min = arr[0];
                for (int i = 1; i < n; i++) {
                    min = Math.min(min, arr[i]);
                }
                int max = 0;
                for (int i = 0; i < n; i++) {
                    // 数组中的每个数字，减去数组中的最小值，就把arr转成了非负数组
                    arr[i] -= min;
                    // 记录数组中的最大值
                    max = Math.max(max, arr[i]);
                }
                // 根据最大值在BASE进制下的位数，决定基数排序做多少轮
                radixSort(arr, n, bits(max));
                // 数组中所有数都减去了最小值，所以最后不要忘了还原
                for (int i = 0; i < n; i++) {
                    arr[i] += min;
                }
            }
            return arr;
        }

        // 返回number在BASE进制下有几位
        public static int bits(int number) {
            int ans = 0;
            while (number > 0) {
                ans++;
                number /= BASE;
            }
            return ans;
        }

        // 基数排序核心代码
        // arr内要保证没有负数
        // n是arr的长度
        // bits是arr中最大值在BASE进制下有几位
        public static void radixSort(int[] arr, int n, int bits) {
            // 理解的时候可以假设BASE = 10
            for (int offset = 1; bits > 0; offset *= BASE, bits--) {
                Arrays.fill(cnts, 0);
                for (int i = 0; i < n; i++) {
                    // 数字提取某一位的技巧
                    cnts[(arr[i] / offset) % BASE]++;
                }
                // 处理成前缀次数累加的形式
                for (int i = 1; i < BASE; i++) {
                    cnts[i] = cnts[i] + cnts[i - 1];
                }
                for (int i = n - 1; i >= 0; i--) {
                    // 前缀数量分区的技巧
                    // 数字提取某一位的技巧
                    help[--cnts[(arr[i] / offset) % BASE]] = arr[i];
                }
                for (int i = 0; i < n; i++) {
                    arr[i] = help[i];
                }
            }
        }

    }

    // TODO 计数排序
    public static void countingSort(int[] arr) {
        if (arr.length == 0) return;

        // 第一步：统计次数
        int max = arr[0];
        for (int v : arr) max = Math.max(max, v);
        int[] cnts = new int[max + 1];
        for (int v : arr) cnts[v]++;

        // 第二步：前缀和
        for (int i = 1; i <= max; i++) {
            cnts[i] += cnts[i - 1];
        }

        // 第三步：从右往左填
        int[] help = new int[arr.length];
        for (int i = arr.length - 1; i >= 0; i--) {
            int v = arr[i];
            help[--cnts[v]] = v;
        }

        // 拷回
        System.arraycopy(help, 0, arr, 0, arr.length);
    }

    // TODO 桶排序
    public static void bucketSort(int[] arr) {
        if (arr.length == 0) return;

        // 1. 找范围
        int min = arr[0], max = arr[0];
        for (int v : arr) {
            min = Math.min(min, v);
            max = Math.max(max, v);
        }
        if (min == max) return; // 全部相同

        // 2. 建桶 + 分配
        int bucketNum = arr.length;
        List<List<Integer>> buckets = new ArrayList<>();
        for (int i = 0; i < bucketNum; i++) {
            buckets.add(new ArrayList<>());
        }
        for (int v : arr) {
            int idx = (int) ((long)(v - min) * (bucketNum - 1) / (max - min));
            buckets.get(idx).add(v);
        }

        // 3. 桶内排序
        for (List<Integer> bucket : buckets) {
            Collections.sort(bucket); // 数据少时可用插入排序
        }

        // 4. 收集
        int i = 0;
        for (List<Integer> bucket : buckets) {
            for (int v : bucket) arr[i++] = v;
        }
    }

    /*
    小和问题
    题目定义
    小和：对于数组中每个数，找出它左边所有比它小的数，把这些数加起来。
    数组的小和累加和 = 所有数的小和之和。
    arr = [1, 3, 4, 2, 5]
    元素	左边比它小的数	小和
    1	无	0
    3	1	1
    4	1, 3	4
    2	1	1
    5	1, 3, 4, 2	10
    小和累加和 = 0 + 1 + 4 + 1 + 10 = 16
    */

    public static class SmallSum {

        public static int MAXN = 100001;

        public static int[] arr = new int[MAXN];

        public static int[] help = new int[MAXN];

        public static int n;

        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            StreamTokenizer in = new StreamTokenizer(br);
            PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
            while (in.nextToken() != StreamTokenizer.TT_EOF) {
                n = (int) in.nval;
                for (int i = 0; i < n; i++) {
                    in.nextToken();
                    arr[i] = (int) in.nval;
                }
                out.println(smallSum(0, n - 1));
            }
            out.flush();
            out.close();
        }

        // 结果比较大，用int会溢出的，所以返回long类型
        // 特别注意溢出这个点，常见坑
        // 返回arr[l...r]范围上，小和的累加和，同时请把arr[l..r]变有序
        // 时间复杂度O(n * logn)
        public static long smallSum(int l, int r) {
            if (l == r) {
                return 0;
            }
            int m = (l + r) / 2;
            return smallSum(l, m) + smallSum(m + 1, r) + merge(l, m, r);
        }

        // 返回跨左右产生的小和累加和，左侧有序、右侧有序，让左右两侧整体有序
        // arr[l...m] arr[m+1...r]
        public static long merge(int l, int m, int r) {
            // 统计部分
            long ans = 0;
            for (int j = m + 1, i = l, sum = 0; j <= r; j++) {
                while (i <= m && arr[i] <= arr[j]) {
                    sum += arr[i++];
                }
                ans += sum;
            }
            // 正常merge
            int i = l;
            int a = l;
            int b = m + 1;
            while (a <= m && b <= r) {
                help[i++] = arr[a] <= arr[b] ? arr[a++] : arr[b++];
            }
            while (a <= m) {
                help[i++] = arr[a++];
            }
            while (b <= r) {
                help[i++] = arr[b++];
            }
            for (i = l; i <= r; i++) {
                arr[i] = help[i];
            }
            return ans;
        }

    }

    // 翻转对数量
    public static class ReversePairs {

        public static int MAXN = 50001;

        public static int[] help = new int[MAXN];

        public static int reversePairs(int[] arr) {
            return counts(arr, 0, arr.length - 1);
        }

        // 统计l...r范围上，翻转对的数量，同时l...r范围统计完后变有序
        // 时间复杂度O(n * logn)
        public static int counts(int[] arr, int l, int r) {
            if (l == r) {
                return 0;
            }
            int m = (l + r) / 2;
            return counts(arr, l, m) + counts(arr, m + 1, r) + merge(arr, l, m, r);
        }

        public static int merge(int[] arr, int l, int m, int r) {
            // 统计部分
            int ans = 0;
            for (int i = l, j = m + 1; i <= m; i++) {
                while (j <= r && (long) arr[i] > (long) arr[j] * 2) {
                    j++;
                }
                ans += j - m - 1;
            }
            // 正常merge
            int i = l;
            int a = l;
            int b = m + 1;
            while (a <= m && b <= r) {
                help[i++] = arr[a] <= arr[b] ? arr[a++] : arr[b++];
            }
            while (a <= m) {
                help[i++] = arr[a++];
            }
            while (b <= r) {
                help[i++] = arr[b++];
            }
            for (i = l; i <= r; i++) {
                arr[i] = help[i];
            }
            return ans;
        }
    }

    //TODO 无序数组中第K大的元素
    public static class RandomizedSelect {

        // 随机选择算法，时间复杂度O(n)
        public static int findKthLargest(int[] nums, int k) {
            return randomizedSelect(nums, nums.length - k);
        }

        // 如果arr排序的话，在i位置的数字是什么
        public static int randomizedSelect(int[] arr, int i) {
            int ans = 0;
            for (int l = 0, r = arr.length - 1; l <= r;) {
                // 随机这一下，常数时间比较大
                // 但只有这一下随机，才能在概率上把时间复杂度收敛到O(n)
                partition(arr, l, r, arr[l + (int) (Math.random() * (r - l + 1))]);
                // 因为左右两侧只需要走一侧
                // 所以不需要临时变量记录全局的first、last
                // 直接用即可
                if (i < first) {
                    r = first - 1;
                } else if (i > last) {
                    l = last + 1;
                } else {
                    ans = arr[i];
                    break;
                }
            }
            return ans;
        }

        // 荷兰国旗问题
        public static int first, last;

        public static void partition(int[] arr, int l, int r, int x) {
            first = l;
            last = r;
            int i = l;
            while (i <= last) {
                if (arr[i] == x) {
                    i++;
                } else if (arr[i] < x) {
                    swap(arr, first++, i++);
                } else {
                    swap(arr, i, last--);
                }
            }
        }

        public static void swap(int[] arr, int i, int j) {
            int tmp = arr[i];
            arr[i] = arr[j];
            arr[j] = tmp;
        }

    }

    // TODO 将数组和减半的最少操作次数
    public class MinimumOperationsToHalveArraySum {

        // 提交时把halveArray1改名为halveArray
        public static int halveArray1(int[] nums) {
            // 大根堆
            PriorityQueue<Double> heap = new PriorityQueue<>((a, b) -> b.compareTo(a));
            double sum = 0;
            for (int num : nums) {
                heap.add((double) num);
                sum += num;
            }
            // sum，整体累加和，-> 要减少的目标！
            sum /= 2;
            int ans = 0;
            for (double minus = 0, cur; minus < sum; ans++, minus += cur) {
                cur = heap.poll() / 2;
                heap.add(cur);
            }
            return ans;
        }

        public static int MAXN = 100001;

        public static long[] heap = new long[MAXN];

        public static int size;

        // 提交时把halveArray2改名为halveArray
        public static int halveArray2(int[] nums) {
            size = nums.length;
            long sum = 0;
            for (int i = size - 1; i >= 0; i--) {
                heap[i] = (long) nums[i] << 20;
                sum += heap[i];
                heapify(i);
            }
            sum /= 2;
            int ans = 0;
            for (long minus = 0; minus < sum; ans++) {
                heap[0] /= 2;
                minus += heap[0];
                heapify(0);
            }
            return ans;
        }

        public static void heapify(int i) {
            int l = i * 2 + 1;
            while (l < size) {
                int best = l + 1 < size && heap[l + 1] > heap[l] ? l + 1 : l;
                best = heap[best] > heap[i] ? best : i;
                if (best == i) {
                    break;
                }
                swap(best, i);
                i = best;
                l = i * 2 + 1;
            }
        }

        public static void swap(int i, int j) {
            long tmp = heap[i];
            heap[i] = heap[j];
            heap[j] = tmp;
        }

    }

}

/*
* 一、常见排序算法对比
算法	        平均时间复杂度	最坏时间复杂度	空间复杂度	稳定性
冒泡排序	    O(n²)	        O(n²)	        O(1)	    [表情]
插入排序	    O(n²)	        O(n²)	        O(1)	    [表情]
希尔排序	    O(n^1.3)	    O(n²)	        O(1)	    [表情]
选择排序	    O(n²)	        O(n²)	        O(1)	    [表情]
归并排序	    O(n log n)	    O(n log n)	    O(n)	    [表情]
快速排序	    O(n log n)	    O(n²)	        O(log n)	[表情]
堆排序	    O(n log n)	    O(n log n)	    O(1)	    [表情]
计数排序	    O(n+k)	        O(n+k)	        O(k)	    [表情]
基数排序	    O(d·(n+k))	    O(d·(n+k))	    O(n+k)	    [表情]
桶排序	    O(n+k)	        O(n²)	        O(n+k)	    [表情]
二、选型决策树
数据量小（n < 50）？
├── 是 → 插入排序（常数小，实际快）
└── 否
    ├── 需要稳定排序？
    │   ├── 是 → 归并排序 / TimSort
    │   └── 否
    │       ├── 数据近乎有序？ → 插入排序 / TimSort
    │       ├── 对最坏情况敏感？ → 堆排序 / 归并排序
    │       └── 追求平均性能 → 快速排序
    └── 数据有范围/基数特点？
        ├── 整数且范围小 → 计数排序
        ├── 整数且位数少 → 基数排序
        └── 均匀分布浮点数 → 桶排序
三、各语言标准库实现
语言	    函数	                底层算法
C++	    std::sort	        Introsort（快排+堆排+插排）
C++	    std::stable_sort	归并排序
Java	Arrays.sort	        Dual-Pivot Quicksort / TimSort
Python	sorted()	        TimSort（归并+插入）
Go	    sort.Slice	        Introsort
四、选型建议总结
场景	            推荐
通用排序	        快排 / Introsort
需要稳定性	    归并 / TimSort
内存受限	        堆排序
近乎有序	        TimSort
整数/固定范围	    计数 / 基数 / 桶排序
小数据量	        插入排序
如果你有更具体的场景（比如数据规模、是否在线排序、是否分布式等），我可以给出更精准的建议。
*
*
*
*
* */
