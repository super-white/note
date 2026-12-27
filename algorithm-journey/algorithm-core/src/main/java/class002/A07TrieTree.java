package class002;

import java.io.*;
import java.util.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

/**
 * @Author: wlf
 * @Date: 2026/12/24 14:52
 * @Description:
 */
public class A07TrieTree {

    // 前缀树
    // 用类描述实现前缀树。不推荐！
    // 测试链接 : https://leetcode.cn/problems/implement-trie-ii-prefix-tree/
    public class TrieTree {

        // 路是数组实现的
        // 提交时把类名、构造方法改为Trie
        class Trie1 {

            class TrieNode {
                public int pass;
                public int end;
                public TrieNode[] nexts;

                public TrieNode() {
                    pass = 0;
                    end = 0;
                    nexts = new TrieNode[26];
                }
            }

            private TrieNode root;

            public Trie1() {
                root = new TrieNode();
            }

            public void insert(String word) {
                TrieNode node = root;
                node.pass++;
                for (int i = 0, path; i < word.length(); i++) { // 从左往右遍历字符
                    path = word.charAt(i) - 'a'; // 由字符，对应成走向哪条路
                    if (node.nexts[path] == null) {
                        node.nexts[path] = new TrieNode();
                    }
                    node = node.nexts[path];
                    node.pass++;
                }
                node.end++;
            }

            // 如果之前word插入过前缀树，那么此时删掉一次
            // 如果之前word没有插入过前缀树，那么什么也不做
            public void erase(String word) {
                if (countWordsEqualTo(word) > 0) {
                    TrieNode node = root;
                    node.pass--;
                    for (int i = 0, path; i < word.length(); i++) {
                        path = word.charAt(i) - 'a';
                        if (--node.nexts[path].pass == 0) {
                            node.nexts[path] = null;
                            return;
                        }
                        node = node.nexts[path];
                    }
                    node.end--;
                }
            }

            // 查询前缀树里，word单词出现了几次
            public int countWordsEqualTo(String word) {
                TrieNode node = root;
                for (int i = 0, path; i < word.length(); i++) {
                    path = word.charAt(i) - 'a';
                    if (node.nexts[path] == null) {
                        return 0;
                    }
                    node = node.nexts[path];
                }
                return node.end;
            }

            // 查询前缀树里，有多少单词以pre做前缀
            public int countWordsStartingWith(String pre) {
                TrieNode node = root;
                for (int i = 0, path; i < pre.length(); i++) {
                    path = pre.charAt(i) - 'a';
                    if (node.nexts[path] == null) {
                        return 0;
                    }
                    node = node.nexts[path];
                }
                return node.pass;
            }

        }
        // 路是哈希表实现的
        // 提交时把类名、构造方法改为Trie
        class Trie2 {

            class TrieNode {
                public int pass;
                public int end;
                HashMap<Integer, TrieNode> nexts;

                public TrieNode() {
                    pass = 0;
                    end = 0;
                    nexts = new HashMap<>();
                }
            }

            private TrieNode root;

            public Trie2() {
                root = new TrieNode();
            }

            public void insert(String word) {
                TrieNode node = root;
                node.pass++;
                for (int i = 0, path; i < word.length(); i++) { // 从左往右遍历字符
                    path = word.charAt(i);
                    if (!node.nexts.containsKey(path)) {
                        node.nexts.put(path, new TrieNode());
                    }
                    node = node.nexts.get(path);
                    node.pass++;
                }
                node.end++;
            }

            public void erase(String word) {
                if (countWordsEqualTo(word) > 0) {
                    TrieNode node = root;
                    TrieNode next;
                    node.pass--;
                    for (int i = 0, path; i < word.length(); i++) {
                        path = word.charAt(i);
                        next = node.nexts.get(path);
                        if (--next.pass == 0) {
                            node.nexts.remove(path);
                            return;
                        }
                        node = next;
                    }
                    node.end--;
                }
            }

            public int countWordsEqualTo(String word) {
                TrieNode node = root;
                for (int i = 0, path; i < word.length(); i++) {
                    path = word.charAt(i);
                    if (!node.nexts.containsKey(path)) {
                        return 0;
                    }
                    node = node.nexts.get(path);
                }
                return node.end;
            }

            public int countWordsStartingWith(String pre) {
                TrieNode node = root;
                for (int i = 0, path; i < pre.length(); i++) {
                    path = pre.charAt(i);
                    if (!node.nexts.containsKey(path)) {
                        return 0;
                    }
                    node = node.nexts.get(path);
                }
                return node.pass;
            }

        }



    }

    // 用固定数组实现前缀树，空间使用是静态的。推荐！
    // 测试链接 : https://www.nowcoder.com/practice/7f8a8553ddbf4eaab749ec988726702b
    // 请同学们务必参考如下代码中关于输入、输出的处理
    // 这是输入输出处理效率很高的写法
    public class TrieTreeP {

        // 如果将来增加了数据量，就改大这个值
        public static int MAXN = 150001;

        public static int[][] tree = new int[MAXN][26];

        public static int[] end = new int[MAXN];

        public static int[] pass = new int[MAXN];

        public static int cnt;

        public static void build() {
            cnt = 1;
        }

        public static void insert(String word) {
            int cur = 1;
            pass[cur]++;
            for (int i = 0, path; i < word.length(); i++) {
                path = word.charAt(i) - 'a';
                if (tree[cur][path] == 0) {
                    tree[cur][path] = ++cnt;
                }
                cur = tree[cur][path];
                pass[cur]++;
            }
            end[cur]++;
        }

        public static int search(String word) {
            int cur = 1;
            for (int i = 0, path; i < word.length(); i++) {
                path = word.charAt(i) - 'a';
                if (tree[cur][path] == 0) {
                    return 0;
                }
                cur = tree[cur][path];
            }
            return end[cur];
        }

        public static int prefixNumber(String pre) {
            int cur = 1;
            for (int i = 0, path; i < pre.length(); i++) {
                path = pre.charAt(i) - 'a';
                if (tree[cur][path] == 0) {
                    return 0;
                }
                cur = tree[cur][path];
            }
            return pass[cur];
        }

        public static void delete(String word) {
            if (search(word) > 0) {
                int cur = 1;
                // 下面这一行代码，讲课的时候没加
                // 本题不会用到pass[1]的信息，所以加不加都可以，不过正确的写法是加上
                pass[cur]--;
                for (int i = 0, path; i < word.length(); i++) {
                    path = word.charAt(i) - 'a';
                    if (--pass[tree[cur][path]] == 0) {
                        tree[cur][path] = 0;
                        return;
                    }
                    cur = tree[cur][path];
                }
                end[cur]--;
            }
        }

        public static void clear() {
            for (int i = 1; i <= cnt; i++) {
                Arrays.fill(tree[i], 0);
                end[i] = 0;
                pass[i] = 0;
            }
        }

        public static int m, op;

        public static String[] splits;

        public static void main(String[] args) throws IOException {
            BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
            PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
            String line = null;
            while ((line = in.readLine()) != null) {
                build();
                m = Integer.valueOf(line);
                for (int i = 1; i <= m; i++) {
                    splits = in.readLine().split(" ");
                    op = Integer.valueOf(splits[0]);
                    if (op == 1) {
                        insert(splits[1]);
                    } else if (op == 2) {
                        delete(splits[1]);
                    } else if (op == 3) {
                        out.println(search(splits[1]) > 0 ? "YES" : "NO");
                    } else if (op == 4) {
                        out.println(prefixNumber(splits[1]));
                    }
                }
                clear();
            }
            out.flush();
            in.close();
            out.close();
        }

    }

    // 牛牛和他的朋友们约定了一套接头密匙系统，用于确认彼此身份
    // 密匙由一组数字序列表示，两个密匙被认为是一致的，如果满足以下条件：
    // 密匙 b 的长度不超过密匙 a 的长度。
    // 对于任意 0 <= i < length(b)，有b[i+1] - b[i] == a[i+1] - a[i]
    // 现在给定了m个密匙 b 的数组，以及n个密匙 a 的数组
    // 请你返回一个长度为 m 的结果数组 ans，表示每个密匙b都有多少一致的密匙
    // 数组 a 和数组 b 中的元素个数均不超过 10^5
    // 1 <= m, n <= 1000
    // 测试链接 : https://www.nowcoder.com/practice/c552d3b4dfda49ccb883a6371d9a6932
    public class CountConsistentKeys {

        public static int[] countConsistentKeys(int[][] b, int[][] a) {
            build();
            StringBuilder builder = new StringBuilder();
            // [3,6,50,10] -> "3#44#-40#"
            for (int[] nums : a) {
                builder.setLength(0);
                for (int i = 1; i < nums.length; i++) {
                    builder.append(String.valueOf(nums[i] - nums[i - 1]) + "#");
                }
                insert(builder.toString());
            }
            int[] ans = new int[b.length];
            for (int i = 0; i < b.length; i++) {
                builder.setLength(0);
                int[] nums = b[i];
                for (int j = 1; j < nums.length; j++) {
                    builder.append(String.valueOf(nums[j] - nums[j - 1]) + "#");
                }
                ans[i] = count(builder.toString());
            }
            clear();
            return ans;
        }

        // 如果将来增加了数据量，就改大这个值
        public static int MAXN = 2000001;

        public static int[][] tree = new int[MAXN][12];

        public static int[] pass = new int[MAXN];

        public static int cnt;

        public static void build() {
            cnt = 1;
        }

        // '0' ~ '9' 10个 0~9
        // '#' 10
        // '-' 11
        public static int path(char cha) {
            if (cha == '#') {
                return 10;
            } else if (cha == '-') {
                return 11;
            } else {
                return cha - '0';
            }
        }

        public static void insert(String word) {
            int cur = 1;
            pass[cur]++;
            for (int i = 0, path; i < word.length(); i++) {
                path = path(word.charAt(i));
                if (tree[cur][path] == 0) {
                    tree[cur][path] = ++cnt;
                }
                cur = tree[cur][path];
                pass[cur]++;
            }
        }

        public static int count(String pre) {
            int cur = 1;
            for (int i = 0, path; i < pre.length(); i++) {
                path = path(pre.charAt(i));
                if (tree[cur][path] == 0) {
                    return 0;
                }
                cur = tree[cur][path];
            }
            return pass[cur];
        }

        public static void clear() {
            for (int i = 1; i <= cnt; i++) {
                Arrays.fill(tree[i], 0);
                pass[i] = 0;
            }
        }

    }

    // 数组中两个数的最大异或值
    // 给你一个整数数组 nums ，返回 nums[i] XOR nums[j] 的最大运算结果，其中 0<=i<=j<=n
    // 1 <= nums.length <= 2 * 10^5
    // 0 <= nums[i] <= 2^31 - 1
    public class TwoNumbersMaximumXor {

        // 前缀树的做法
        // 好想
        public static int findMaximumXOR1(int[] nums) {
            build(nums);
            int ans = 0;
            for (int num : nums) {
                ans = Math.max(ans, maxXor(num));
            }
            clear();
            return ans;
        }

        // 准备这么多静态空间就够了，实验出来的
        // 如果测试数据升级了规模，就改大这个值
        public static int MAXN = 3000001;

        public static int[][] tree = new int[MAXN][2];

        // 前缀树目前使用了多少空间
        public static int cnt;

        // 数字只需要从哪一位开始考虑
        public static int high;

        public static void build(int[] nums) {
            cnt = 1;
            // 找个最大值
            int max = Integer.MIN_VALUE;
            for (int num : nums) {
                max = Math.max(num, max);
            }
            // 计算数组最大值的二进制状态，有多少个前缀的0
            // 可以忽略这些前置的0，从left位开始考虑
            high = 31 - Integer.numberOfLeadingZeros(max);
            for (int num : nums) {
                insert(num);
            }
        }

        public static void insert(int num) {
            int cur = 1;
            for (int i = high, path; i >= 0; i--) {
                path = (num >> i) & 1;
                if (tree[cur][path] == 0) {
                    tree[cur][path] = ++cnt;
                }
                cur = tree[cur][path];
            }
        }

        public static int maxXor(int num) {
            // 最终异或的结果(尽量大)
            int ans = 0;
            // 前缀树目前来到的节点编号
            int cur = 1;
            for (int i = high, status, want; i >= 0; i--) {
                // status : num第i位的状态
                status = (num >> i) & 1;
                // want : num第i位希望遇到的状态
                want = status ^ 1;
                if (tree[cur][want] == 0) { // 询问前缀树，能不能达成
                    // 不能达成
                    want ^= 1;
                }
                // want变成真的往下走的路
                ans |= (status ^ want) << i;
                cur = tree[cur][want];
            }
            return ans;
        }

        public static void clear() {
            for (int i = 1; i <= cnt; i++) {
                tree[i][0] = tree[i][1] = 0;
            }
        }

        // 用哈希表的做法
        // 难想
        public int findMaximumXOR2(int[] nums) {
            int max = Integer.MIN_VALUE;
            for (int num : nums) {
                max = Math.max(num, max);
            }
            int ans = 0;
            HashSet<Integer> set = new HashSet<>();
            for (int i = 31 - Integer.numberOfLeadingZeros(max); i >= 0; i--) {
                // ans : 31....i+1 已经达成的目标
                int better = ans | (1 << i);
                set.clear();
                for (int num : nums) {
                    // num : 31.....i 这些状态保留，剩下全成0
                    num = (num >> i) << i;
                    set.add(num);
                    // num ^ 某状态 是否能 达成better目标，就在set中找 某状态 : better ^ num
                    if (set.contains(better ^ num)) {
                        ans = better;
                        break;
                    }
                }
            }
            return ans;
        }

        class Solution {

            class TreeNode {
                TreeNode[] child = new TreeNode[2];
            }

            TreeNode root = new TreeNode();

            public int findMaximumXOR(int[] nums) {

                for (int num : nums){
                    insert(num);
                }
                int ans = 0;
                for (int num:nums){
                    ans = Math.max(ans,query(num));
                }
                return ans;

            }

            public void insert(int num) {
                TreeNode node = root;
                for (int i = 30; i>=0; i--) {
                    int idx = (num >> i) & 1;
                    if (node.child[idx] == null) {
                        node.child[idx] = new TreeNode();
                    }
                    node = node.child[idx];
                }
            }

            public int query(int num) {
                TreeNode node = root;
                int res = 0;
                for (int i = 30; i>= 0; i--){
                    int cur = (num >> i) & 1;
                    int position = cur ^ 1;

                    if (node.child[position] != null) {
                        res |= (1 <<i);
                        node = node.child[position];
                    } else {

                        node = node.child[cur];
                    }
                }
                return res;
            }
        }

    }

    // 在二维字符数组中搜索可能的单词
    // 给定一个 m x n 二维字符网格 board 和一个单词（字符串）列表 words
    // 返回所有二维网格上的单词。单词必须按照字母顺序，通过 相邻的单元格 内的字母构成
    // 其中“相邻”单元格是那些水平相邻或垂直相邻的单元格
    // 同一个单元格内的字母在一个单词中不允许被重复使用
    // 1 <= m, n <= 12
    // 1 <= words.length <= 3 * 10^4
    // 1 <= words[i].length <= 10
    public class WordSearchII {

        public static List<String> findWords(char[][] board, String[] words) {
            build(words);
            List<String> ans = new ArrayList<>();
            for (int i = 0; i < board.length; i++) {
                for (int j = 0; j < board[0].length; j++) {
                    dfs(board, i, j, 1, ans);
                }
            }
            clear();
            return ans;
        }

        // board : 二维网格
        // i,j : 此时来到的格子位置，i行、j列
        // t : 前缀树的编号
        // List<String> ans : 收集到了哪些字符串，都放入ans
        // 返回值 : 收集到了几个字符串
        public static int dfs(char[][] board, int i, int j, int t, List<String> ans) {
            // 越界 或者 走了回头路，直接返回0
            if (i < 0 || i == board.length || j < 0 || j == board[0].length || board[i][j] == 0) {
                return 0;
            }
            // 不越界 且 不是回头路
            // 用tmp记录当前字符
            char tmp = board[i][j];
            // 路的编号
            // a -> 0
            // b -> 1
            // ...
            // z -> 25
            int road = tmp - 'a';
            t = tree[t][road];
            if (pass[t] == 0) {
                return 0;
            }
            // i，j位置有必要来
            // fix ：从当前i，j位置出发，一共收集到了几个字符串
            int fix = 0;
            if (end[t] != null) {
                fix++;
                ans.add(end[t]);
                end[t] = null;
            }
            // 把i，j位置的字符，改成0，后续的过程，是不可以再来到i，j位置的！
            board[i][j] = 0;
            fix += dfs(board, i - 1, j, t, ans);
            fix += dfs(board, i + 1, j, t, ans);
            fix += dfs(board, i, j - 1, t, ans);
            fix += dfs(board, i, j + 1, t, ans);
            pass[t] -= fix;
            board[i][j] = tmp;
            return fix;
        }

        public static int MAXN = 10001;

        public static int[][] tree = new int[MAXN][26];

        public static int[] pass = new int[MAXN];

        public static String[] end = new String[MAXN];

        public static int cnt;

        public static void build(String[] words) {
            cnt = 1;
            for (String word : words) {
                int cur = 1;
                pass[cur]++;
                for (int i = 0, path; i < word.length(); i++) {
                    path = word.charAt(i) - 'a';
                    if (tree[cur][path] == 0) {
                        tree[cur][path] = ++cnt;
                    }
                    cur = tree[cur][path];
                    pass[cur]++;
                }
                end[cur] = word;
            }
        }

        public static void clear() {
            for (int i = 1; i <= cnt; i++) {
                Arrays.fill(tree[i], 0);
                pass[i] = 0;
                end[i] = null;
            }
        }

    }

    // 利用前缀和快速得到区域累加和
    /*
    * 给定一个整数数组  nums，处理以下类型的多个查询:
        计算索引 left 和 right （包含 left 和 right）之间的 nums 元素的 和 ，其中 left <= right
        实现 NumArray 类：
        NumArray(int[] nums) 使用数组 nums 初始化对象
        int sumRange(int left, int right) 返回数组 nums 中索引 left 和 right 之间的元素的 总和 ，包含 left 和 right 两点（也就是 nums[left] + nums[left + 1] + ... + nums[right] )
    * */
    public class PrefixSumArray {

        class NumArray {

            public int[] sum;

            public NumArray(int[] nums) {
                sum = new int[nums.length + 1];
                for (int i = 1; i <= nums.length; i++) {
                    sum[i] = sum[i - 1] + nums[i - 1];
                }
            }

            public int sumRange(int left, int right) {
                return sum[right + 1] - sum[left];
            }
        }

    }

    // 返回无序数组中累加和为给定值的最长子数组长度
    // 给定一个无序数组arr, 其中元素可正、可负、可0
    // 给定一个整数aim
    // 求arr所有子数组中累加和为aim的最长子数组长度
    // 测试链接 : https://www.nowcoder.com/practice/36fb0fd3c656480c92b569258a1223d5
    // 请同学们务必参考如下代码中关于输入、输出的处理
    // 这是输入输出处理效率很高的写法
    // 提交以下的code，提交时请把类名改成"Main"，可以直接通过
    public class LongestSubarraySumEqualsAim {

        public static int MAXN = 100001;

        public static int[] arr = new int[MAXN];

        public static int n, aim;

        // key : 某个前缀和
        // value : 这个前缀和最早出现的位置
        public static HashMap<Integer, Integer> map = new HashMap<>();

        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            StreamTokenizer in = new StreamTokenizer(br);
            PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
            while (in.nextToken() != StreamTokenizer.TT_EOF) {
                n = (int) in.nval;
                in.nextToken();
                aim = (int) in.nval;
                for (int i = 0; i < n; i++) {
                    in.nextToken();
                    arr[i] = (int) in.nval;
                }
                out.println(compute());
            }
            out.flush();
            out.close();
            br.close();
        }

        public static int compute() {
            map.clear();
            // 重要 : 0这个前缀和，一个数字也没有的时候，就存在了
            map.put(0, -1);
            int ans = 0;
            for (int i = 0, sum = 0; i < n; i++) {
                sum += arr[i];
                if (map.containsKey(sum - aim)) {
                    ans = Math.max(ans, i - map.get(sum - aim));
                }
                if (!map.containsKey(sum)) {
                    map.put(sum, i);
                }
            }
            return ans;
        }

    }

    // 返回无序数组中累加和为给定值的子数组个数
    public class NumberOfSubarraySumEqualsAim {

        public static int subarraySum(int[] nums, int aim) {
            HashMap<Integer, Integer> map = new HashMap<>();
            // 0这个前缀和，在没有任何数字的时候，已经有1次了
            map.put(0, 1);
            int ans = 0;
            for (int i = 0, sum = 0; i < nums.length; i++) {
                // sum : 0...i前缀和
                sum += nums[i];
                ans += map.getOrDefault(sum - aim, 0);
                map.put(sum, map.getOrDefault(sum, 0) + 1);
            }
            return ans;
        }

    }

    // 返回无序数组中正数和负数个数相等的最长子数组长度
    // 给定一个无序数组arr，其中元素可正、可负、可0
    // 求arr所有子数组中正数与负数个数相等的最长子数组的长度
    // 测试链接 : https://www.nowcoder.com/practice/545544c060804eceaed0bb84fcd992fb
    // 请同学们务必参考如下代码中关于输入、输出的处理
    // 这是输入输出处理效率很高的写法
    // 提交以下的code，提交时请把类名改成"Main"，可以直接通过
    public class PositivesEqualsNegtivesLongestSubarray {

        public static int MAXN = 100001;

        public static int[] arr = new int[MAXN];

        public static int n;

        public static HashMap<Integer, Integer> map = new HashMap<>();

        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            StreamTokenizer in = new StreamTokenizer(br);
            PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
            while (in.nextToken() != StreamTokenizer.TT_EOF) {
                n = (int) in.nval;
                for (int i = 0, num; i < n; i++) {
                    in.nextToken();
                    num = (int) in.nval;
                    arr[i] = num != 0 ? (num > 0 ? 1 : -1) : 0;
                }
                out.println(compute());
            }
            out.flush();
            out.close();
            br.close();
        }

        public static int compute() {
            map.clear();
            map.put(0, -1);
            int ans = 0;
            for (int i = 0, sum = 0; i < n; i++) {
                sum += arr[i];
                if (map.containsKey(sum)) {
                    ans = Math.max(ans, i - map.get(sum));
                } else {
                    map.put(sum, i);
                }
            }
            return ans;
        }

    }

    // 表现良好的最长时间段
    // 给你一份工作时间表 hours，上面记录着某一位员工每天的工作小时数
    // 我们认为当员工一天中的工作小时数大于 8 小时的时候，那么这一天就是 劳累的一天
    // 所谓 表现良好的时间段 ，意味在这段时间内，「劳累的天数」是严格 大于 不劳累的天数
    // 请你返回 表现良好时间段 的最大长度
    public class LongestWellPerformingInterval {

        public static int longestWPI(int[] hours) {
            // 某个前缀和，最早出现的位置
            HashMap<Integer, Integer> map = new HashMap<>();
            // 0这个前缀和，最早出现在-1，一个数也没有的时候
            map.put(0, -1);
            int ans = 0;
            for (int i = 0, sum = 0; i < hours.length; i++) {
                sum += hours[i] > 8 ? 1 : -1;
                if (sum > 0) {
                    ans = i + 1;
                } else {
                    // sum <= 0
                    if (map.containsKey(sum - 1)) {
                        ans = Math.max(ans, i - map.get(sum - 1));
                    }
                }
                if (!map.containsKey(sum)) {
                    map.put(sum, i);
                }
            }
            return ans;
        }

    }

    // 使数组和能被P整除
    // 给你一个正整数数组 nums，请你移除 最短 子数组（可以为 空）
    // 使得剩余元素的 和 能被 p 整除。 不允许 将整个数组都移除。
    // 请你返回你需要移除的最短子数组的长度，如果无法满足题目要求，返回 -1 。
    // 子数组 定义为原数组中连续的一组元素。
    public class Code06_MakeSumDivisibleByP {

        public static int minSubarray(int[] nums, int p) {
            // 整体余数
            int mod = 0;
            for (int num : nums) {
                mod = (mod + num) % p;
            }
            if (mod == 0) {
                return 0;
            }
            // key : 前缀和%p的余数
            // value : 最晚出现的位置
            HashMap<Integer, Integer> map = new HashMap<>();
            map.put(0, -1);
            int ans = Integer.MAX_VALUE;
            for (int i = 0, cur = 0, find; i < nums.length; i++) {
                // 0...i这部分的余数
                cur = (cur + nums[i]) % p;
                find = cur >= mod ? (cur - mod) : (cur + p - mod);
                // find = (cur + p - mod) % p;
                if (map.containsKey(find)) {
                    ans = Math.min(ans, i - map.get(find));
                }
                map.put(cur, i);
            }
            return ans == nums.length ? -1 : ans;
        }

    }

    // 每个元音包含偶数次的最长子字符串
    // 给你一个字符串 s ，请你返回满足以下条件的最长子字符串的长度
    // 每个元音字母，即 'a'，'e'，'i'，'o'，'u'
    // 在子字符串中都恰好出现了偶数次。
    public class EvenCountsLongestSubarray {

        public static int findTheLongestSubstring(String s) {
            int n = s.length();
            // 只有5个元音字符，状态就5位
            int[] map = new int[32];
            // map[0...31] = -2
            // map[01100] = -2, 这个状态之前没出现过
            Arrays.fill(map, -2);
            map[0] = -1;
            int ans = 0;
            for (int i = 0, status = 0, m; i < n; i++) {
                // status : 0....i-1字符串上，aeiou的奇偶性
                // s[i] = 当前字符
                // 情况1 : 当前字符不是元音，status不变
                // 情况2 : 当前字符是元音，a~u(0~4)，修改相应的状态
                m = move(s.charAt(i));
                if (m != -1) {
                    status ^= 1 << m;
                }
                // status:  0....i字符串上，aeiou的奇偶性
                // 同样的状态，之前最早出现在哪
                if (map[status] != -2) {
                    ans = Math.max(ans, i - map[status]);
                } else {
                    map[status] = i;
                }
            }
            return ans;
        }

        public static int move(char cha) {
            switch (cha) {
                case 'a': return 0;
                case 'e': return 1;
                case 'i': return 2;
                case 'o': return 3;
                case 'u': return 4;
                default: return -1;
            }
        }

    }
}
