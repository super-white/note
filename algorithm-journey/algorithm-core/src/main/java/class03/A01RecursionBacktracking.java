package class03;

import java.io.*;
import java.util.*;

/**
 * @Author: wlf
 * @Date: 2026/12/22 13:17
 * @Description:
 */
public class A01RecursionBacktracking {

    // 递归
    public class RecursionSolution {

        // TODO 获取数组最大值
        public static int getMaxValue(int[] arr) {
            return f(arr, 0, arr.length - 1);
        }

        // arr[l....r]范围上的最大值
        public static int f(int[] arr, int l, int r) {
            if (l == r) {
                return arr[l];
            }
            int m = (l + r) / 2;
            int lmax = f(arr, l, m);
            int rmax = f(arr, m + 1, r);
            return Math.max(lmax, rmax);
        }

        public static void main(String[] args) {
            int[] arr = { 3, 8, 7, 6, 4, 5, 1, 2 };
            System.out.println("数组最大值 : " + getMaxValue(arr));
        }
    }

    // 字符串的全部子序列
    // 子序列本身是可以有重复的，只是这个题目要求去重
    public class Subsequences {

        public static String[] generatePermutation1(String str) {
            char[] s = str.toCharArray();
            HashSet<String> set = new HashSet<>();
            f1(s, 0, new StringBuilder(), set);
            int m = set.size();
            String[] ans = new String[m];
            int i = 0;
            for (String cur : set) {
                ans[i++] = cur;
            }
            return ans;
        }

        // s[i...]，之前决定的路径path，set收集结果时去重
        public static void f1(char[] s, int i, StringBuilder path, HashSet<String> set) {
            if (i == s.length) {
                set.add(path.toString());
            } else {
                path.append(s[i]); // 加到路径中去
                f1(s, i + 1, path, set);
                path.deleteCharAt(path.length() - 1); // 从路径中移除
                f1(s, i + 1, path, set);
            }
        }

        public static String[] generatePermutation2(String str) {
            char[] s = str.toCharArray();
            HashSet<String> set = new HashSet<>();
            f2(s, 0, new char[s.length], 0, set);
            int m = set.size();
            String[] ans = new String[m];
            int i = 0;
            for (String cur : set) {
                ans[i++] = cur;
            }
            return ans;
        }

        public static void f2(char[] s, int i, char[] path, int size, HashSet<String> set) {
            if (i == s.length) {
                set.add(String.valueOf(path, 0, size));
            } else {
                path[size] = s[i];
                f2(s, i + 1, path, size + 1, set);
                f2(s, i + 1, path, size, set);
            }
        }

    }

    // 给你一个整数数组 nums ，其中可能包含重复元素，请你返回该数组所有可能的组合
    // 答案 不能 包含重复的组合。返回的答案中，组合可以按 任意顺序 排列
    // 注意其实要求返回的不是子集，因为子集一定是不包含相同元素的，要返回的其实是不重复的组合
    // 比如输入：nums = [1,2,2]
    // 输出：[[],[1],[1,2],[1,2,2],[2],[2,2]]
    public class Combinations {

        public static List<List<Integer>> subsetsWithDup(int[] nums) {
            List<List<Integer>> ans = new ArrayList<>();
            Arrays.sort(nums);
            f(nums, 0, new int[nums.length], 0, ans);
            return ans;
        }

        public static void f(int[] nums, int i, int[] path, int size, List<List<Integer>> ans) {
            if (i == nums.length) {
                ArrayList<Integer> cur = new ArrayList<>();
                for (int j = 0; j < size; j++) {
                    cur.add(path[j]);
                }
                ans.add(cur);
            } else {
                // 下一组的第一个数的位置
                int j = i + 1;
                while (j < nums.length && nums[i] == nums[j]) {
                    j++;
                }
                // 当前数x，要0个
                f(nums, j, path, size, ans);
                // 当前数x，要1个、要2个、要3个...都尝试
                for (; i < j; i++) {
                    path[size++] = nums[i];
                    f(nums, j, path, size, ans);
                }
            }
        }

    }

    // 没有重复项数字的全排列
    public class Permutations {

        public static List<List<Integer>> permute(int[] nums) {
            List<List<Integer>> ans = new ArrayList<>();
            f(nums, 0, ans);
            return ans;
        }

        public static void f(int[] nums, int i, List<List<Integer>> ans) {
            if (i == nums.length) {
                List<Integer> cur = new ArrayList<>();
                for (int num : nums) {
                    cur.add(num);
                }
                ans.add(cur);
            } else {
                for (int j = i; j < nums.length; j++) {
                    swap(nums, i, j);
                    f(nums, i + 1, ans);
                    swap(nums, i, j); // 特别重要，课上进行了详细的图解
                }
            }
        }

        public static void swap(int[] nums, int i, int j) {
            int tmp = nums[i];
            nums[i] = nums[j];
            nums[j] = tmp;
        }

        public static void main(String[] args) {
            int[] nums = { 1, 2, 3 };
            List<List<Integer>> ans = permute(nums);
            for (List<Integer> list : ans) {
                for (int num : list) {
                    System.out.print(num + " ");
                }
                System.out.println();
            }
        }

    }

    // 有重复项数组的去重全排列
    public class PermutationWithoutRepetition {

        public static List<List<Integer>> permuteUnique(int[] nums) {
            List<List<Integer>> ans = new ArrayList<>();
            f(nums, 0, ans);
            return ans;
        }

        public static void f(int[] nums, int i, List<List<Integer>> ans) {
            if (i == nums.length) {
                List<Integer> cur = new ArrayList<>();
                for (int num : nums) {
                    cur.add(num);
                }
                ans.add(cur);
            } else {
                HashSet<Integer> set = new HashSet<>();
                for (int j = i; j < nums.length; j++) {
                    // nums[j]没有来到过i位置，才会去尝试
                    if (!set.contains(nums[j])) {
                        set.add(nums[j]);
                        swap(nums, i, j);
                        f(nums, i + 1, ans);
                        swap(nums, i, j);
                    }
                }
            }
        }

        public static void swap(int[] nums, int i, int j) {
            int tmp = nums[i];
            nums[i] = nums[j];
            nums[j] = tmp;
        }

    }

    // TODO 用递归函数逆序栈
    public class ReverseStackWithRecursive {

        public static void reverse(Stack<Integer> stack) {
            if (stack.isEmpty()) {
                return;
            }
            int num = bottomOut(stack);
            reverse(stack);
            stack.push(num);
        }


        /*  bottomOut([1,2,3,4,5])，栈顶在右边
        *   调用栈深度    栈状态(顶→底)      pop出的ans    动作
            ──────────────────────────────────────────────────
            第1层        [5,4,3,2,1]         ans=5        栈非空 → 递归
            第2层        [4,3,2,1]           ans=4        栈非空 → 递归
            第3层        [3,2,1]             ans=3        栈非空 → 递归
            第4层        [2,1]               ans=2        栈非空 → 递归
            第5层        [1]                 ans=1        栈空! → return 1 ← 找到栈底！
            ──────────── 开始回溯 ────────────────────────────
            第4层回溯    栈=[]               压回 2       [2]
            第3层回溯    栈=[2]              压回 3       [3,2]
            第2层回溯    栈=[3,2]            压回 4       [4,3,2]
            第1层回溯    栈=[4,3,2]          压回 5       [5,4,3,2]
            ──────────────────────────────────────────────────
            最终：返回 1（原栈底），栈变为 [5,4,3,2]（1被拿走了）
        * */
        // 栈底元素移除掉，上面的元素盖下来
        // 返回移除掉的栈底元素
        public static int bottomOut(Stack<Integer> stack) {
            int ans = stack.pop();
            if (stack.isEmpty()) {
                return ans;
            } else {
                int last = bottomOut(stack);
                stack.push(ans);
                return last;
            }
        }

        public static void main(String[] args) {
            Stack<Integer> stack = new Stack<Integer>();
            stack.push(1);
            stack.push(2);
            stack.push(3);
            stack.push(4);
            stack.push(5);
            reverse(stack);
            while (!stack.isEmpty()) {
                System.out.println(stack.pop());
            }
        }
    }

    // 用递归函数排序栈
    // 栈只提供push、pop、isEmpty三个方法
    // 请完成无序栈的排序，要求排完序之后，从栈顶到栈底从小到大
    // 只能使用栈提供的push、pop、isEmpty三个方法、以及递归函数
    // 除此之外不能使用任何的容器，数组也不行
    // 就是排序过程中只能用：
    // 1) 栈提供的push、pop、isEmpty三个方法
    // 2) 递归函数，并且返回值最多为单个整数
    public class SortStackWithRecursive {

        public static void sort(Stack<Integer> stack) {
            int deep = deep(stack);
            while (deep > 0) {
                int max = max(stack, deep);
                int k = times(stack, deep, max);
                down(stack, deep, max, k);
                deep -= k;
            }
        }

        // 返回栈的深度
        // 不改变栈的数据状况
        public static int deep(Stack<Integer> stack) {
            if (stack.isEmpty()) {
                return 0;
            }
            int num = stack.pop();
            int deep = deep(stack) + 1;
            stack.push(num);
            return deep;
        }

        // 从栈当前的顶部开始，往下数deep层
        // 返回这deep层里的最大值
        public static int max(Stack<Integer> stack, int deep) {
            if (deep == 0) {
                return Integer.MIN_VALUE;
            }
            int num = stack.pop();
            int restMax = max(stack, deep - 1);
            int max = Math.max(num, restMax);
            stack.push(num);
            return max;
        }

        // 从栈当前的顶部开始，往下数deep层，已知最大值是max了
        // 返回，max出现了几次，不改变栈的数据状况
        public static int times(Stack<Integer> stack, int deep, int max) {
            if (deep == 0) {
                return 0;
            }
            int num = stack.pop();
            int restTimes = times(stack, deep - 1, max);
            int times = restTimes + (num == max ? 1 : 0);
            stack.push(num);
            return times;
        }

        // 从栈当前的顶部开始，往下数deep层，已知最大值是max，出现了k次
        // 请把这k个最大值沉底，剩下的数据状况不变
        public static void down(Stack<Integer> stack, int deep, int max, int k) {
            if (deep == 0) {
                for (int i = 0; i < k; i++) {
                    stack.push(max);
                }
            } else {
                int num = stack.pop();
                down(stack, deep - 1, max, k);
                if (num != max) {
                    stack.push(num);
                }
            }
        }

        // 为了测试
        // 生成随机栈
        public static Stack<Integer> randomStack(int n, int v) {
            Stack<Integer> ans = new Stack<Integer>();
            for (int i = 0; i < n; i++) {
                ans.add((int) (Math.random() * v));
            }
            return ans;
        }

        // 为了测试
        // 检测栈是不是从顶到底依次有序
        public static boolean isSorted(Stack<Integer> stack) {
            int step = Integer.MIN_VALUE;
            while (!stack.isEmpty()) {
                if (step > stack.peek()) {
                    return false;
                }
                step = stack.pop();
            }
            return true;
        }

        // 为了测试
        public static void main(String[] args) {
            Stack<Integer> test = new Stack<Integer>();
            test.add(1);
            test.add(5);
            test.add(4);
            test.add(5);
            test.add(3);
            test.add(2);
            test.add(3);
            test.add(1);
            test.add(4);
            test.add(2);
            sort(test);
            while (!test.isEmpty()) {
                System.out.println(test.pop());
            }

            // 随机测试
            int N = 20;
            int V = 20;
            int testTimes = 20000;
            System.out.println("测试开始");
            for (int i = 0; i < testTimes; i++) {
                int n = (int) (Math.random() * N);
                Stack<Integer> stack = randomStack(n, V);
                sort(stack);
                if (!isSorted(stack)) {
                    System.out.println("出错了!");
                    break;
                }
            }
            System.out.println("测试结束");
        }

    }

    // 打印n层汉诺塔问题的最优移动轨迹
    public class TowerOfHanoi {

        public static void hanoi(int n) {
            if (n > 0) {
                f(n, "左", "右", "中");
            }
        }

        public static void f(int i, String from, String to, String other) {
            if (i == 1) {
                System.out.println("移动圆盘 1 从 " + from + " 到 " + to);
            } else {
                f(i - 1, from, other, to);
                System.out.println("移动圆盘 " + i + " 从 " + from + " 到 " + to);
                f(i - 1, other, to, from);
            }
        }

        public static void main(String[] args) {
            int n = 3;
            hanoi(n);
        }

    }

    // TODO hard 不会 含有嵌套的表达式求值
    // 力扣上本题为会员题，所以额外提供了牛客网的测试链接
    // 如果在牛客网上提交，请将函数名从calculate改为solve
    // 测试链接 : https://leetcode.cn/problems/basic-calculator-iii/
    // 测试链接 : https://www.nowcoder.com/practice/c215ba61c8b1443b996351df929dc4d4
    /*
    *   实现一个基础计算器，计算表达式字符串的值。
        表达式仅包含非负整数、`+`、`-`、`*`、`/`、左括号 `(`、右括号 `)`。整数除法向零截断。
        保证输入表达式一定合法，所有中间结果范围在 `[-2^31, 2^31 - 1]`。
        不允许直接使用 `eval` 这类内置表达式求值函数。
        **示例**
        - `s = "1+1"` → 2
        - `s = "6-4/2"` → 4
        - `s = "2*(5+5*2)/3+(6/2+8)"` → 21
        **约束**
        - `1 <= s.length <= 10^4`
        - `s` 由数字、`+ - * / ( )`（可选空格）组成，表达式合法
    *
    *
    * */
    public class BasicCalculatorIII {

        public static int calculate(String str) {
            where = 0;
            return f(str.toCharArray(), 0);
        }

        public static int where;

        // s[i....]开始计算，遇到字符串终止 或者 遇到)停止
        // 返回 : 自己负责的这一段，计算的结果
        // 返回之间，更新全局变量where，为了上游函数知道从哪继续！
        public static int f(char[] s, int i) {
            int cur = 0;
            ArrayList<Integer> numbers = new ArrayList<>();
            ArrayList<Character> ops = new ArrayList<>();
            while (i < s.length && s[i] != ')') {
                if (s[i] >= '0' && s[i] <= '9') {
                    cur = cur * 10 + s[i++] - '0';
                } else if (s[i] != '(') {
                    // 遇到了运算符 + - * /
                    push(numbers, ops, cur, s[i++]);
                    cur = 0;
                } else {
                    // i (.....)
                    // 遇到了左括号！
                    cur = f(s, i + 1);
                    i = where + 1;
                }
            }
            push(numbers, ops, cur, '+');
            where = i;
            return compute(numbers, ops);
        }

        public static void push(ArrayList<Integer> numbers, ArrayList<Character> ops, int cur, char op) {
            int n = numbers.size();
            if (n == 0 || ops.get(n - 1) == '+' || ops.get(n - 1) == '-') {
                numbers.add(cur);
                ops.add(op);
            } else {
                int topNumber = numbers.get(n - 1);
                char topOp = ops.get(n - 1);
                if (topOp == '*') {
                    numbers.set(n - 1, topNumber * cur);
                } else {
                    numbers.set(n - 1, topNumber / cur);
                }
                ops.set(n - 1, op);
            }
        }

        public static int compute(ArrayList<Integer> numbers, ArrayList<Character> ops) {
            int n = numbers.size();
            int ans = numbers.get(0);
            for (int i = 1; i < n; i++) {
                ans += ops.get(i - 1) == '+' ? numbers.get(i) : -numbers.get(i);
            }
            return ans;
        }

    }

    //TODO 含有嵌套的字符串解码
    public class DecodeString {

        public static String decodeString(String str) {
            where = 0;
            return f(str.toCharArray(), 0);
        }

        public static int where;

        // s[i....]开始计算，遇到字符串终止 或者 遇到 ] 停止
        // 返回 : 自己负责的这一段字符串的结果
        // 返回之间，更新全局变量where，为了上游函数知道从哪继续！
        /*
        * 给定一个经过编码的字符串，返回它解码后的字符串。
        编码规则为: k[encoded_string]，表示其中方括号内部的 encoded_string 正好重复 k 次。注意 k 保证为正整数。
        你可以认为输入字符串总是有效的；输入字符串中没有额外的空格，且输入的方括号总是符合格式要求的。
        此外，你可以认为原始数据不包含数字，所有的数字只表示重复的次数 k ，例如不会出现像 3a 或 2[4] 的输入。
        测试用例保证输出的长度不会超过 105。
        输入：s = "3[a]2[bc]"
        输出："aaabcbc"
        * */
        public static String f(char[] s, int i) {
            StringBuilder path = new StringBuilder();
            int cnt = 0;
            while (i < s.length && s[i] != ']') {
                if ((s[i] >= 'a' && s[i] <= 'z') || (s[i] >= 'A' && s[i] <= 'Z')) {
                    path.append(s[i++]);
                } else if (s[i] >= '0' && s[i] <= '9') {
                    cnt = cnt * 10 + s[i++] - '0';
                } else {
                    // 遇到 [
                    // cnt = 7 * ?
                    path.append(get(cnt, f(s, i + 1)));
                    i = where + 1;
                    cnt = 0;
                }
            }
            where = i;
            return path.toString();
        }

        public static String get(int cnt, String str) {
            StringBuilder builder = new StringBuilder();
            for (int i = 0; i < cnt; i++) {
                builder.append(str);
            }
            return builder.toString();
        }

    }

    // TODO 不会 含有嵌套的分子式求原子数量
    public class Code03_NumberOfAtoms {

        public static String countOfAtoms(String str) {
            where = 0;
            TreeMap<String, Integer> map = f(str.toCharArray(), 0);
            StringBuilder ans = new StringBuilder();
            for (String key : map.keySet()) {
                ans.append(key);
                int cnt = map.get(key);
                if (cnt > 1) {
                    ans.append(cnt);
                }
            }
            return ans.toString();
        }

        public static int where;

        // s[i....]开始计算，遇到字符串终止 或者 遇到 ) 停止
        // 返回 : 自己负责的这一段字符串的结果，有序表！
        // 返回之间，更新全局变量where，为了上游函数知道从哪继续！
        public static TreeMap<String, Integer> f(char[] s, int i) {
            // ans是总表
            TreeMap<String, Integer> ans = new TreeMap<>();
            // 之前收集到的名字，历史一部分
            StringBuilder name = new StringBuilder();
            // 之前收集到的有序表，历史一部分
            TreeMap<String, Integer> pre = null;
            // 历史翻几倍
            int cnt = 0;
            while (i < s.length && s[i] != ')') {
                if (s[i] >= 'A' && s[i] <= 'Z' || s[i] == '(') {
                    fill(ans, name, pre, cnt);
                    name.setLength(0);
                    pre = null;
                    cnt = 0;
                    if (s[i] >= 'A' && s[i] <= 'Z') {
                        name.append(s[i++]);
                    } else {
                        // 遇到 (
                        pre = f(s, i + 1);
                        i = where + 1;
                    }
                } else if (s[i] >= 'a' && s[i] <= 'z') {
                    name.append(s[i++]);
                } else {
                    cnt = cnt * 10 + s[i++] - '0';
                }
            }
            fill(ans, name, pre, cnt);
            where = i;
            return ans;
        }

        public static void fill(TreeMap<String, Integer> ans, StringBuilder name, TreeMap<String, Integer> pre, int cnt) {
            if (name.length() > 0 || pre != null) {
                cnt = cnt == 0 ? 1 : cnt;
                if (name.length() > 0) {
                    String key = name.toString();
                    ans.put(key, ans.getOrDefault(key, 0) + cnt);
                } else {
                    for (String key : pre.keySet()) {
                        ans.put(key, ans.getOrDefault(key, 0) + pre.get(key) * cnt);
                    }
                }
            }
        }

        class Solution {
            public String countOfAtoms(String formula) {
                Deque<Map<String, Integer>> stack = new ArrayDeque<>();
                stack.push(new HashMap<>());
                int i = 0, n = formula.length();
                while (i < n) {
                    char c = formula.charAt(i);
                    if (c == '(') {
                        stack.push(new HashMap<>());
                        i++;
                    } else if (c == ')') {
                        i++;
                        int num = 0;
                        while (i < n && Character.isDigit(formula.charAt(i))) {
                            num = num * 10 + formula.charAt(i) - '0';
                            i++;
                        }
                        if (num == 0) num = 1;
                        Map<String, Integer> cur = stack.pop();
                        Map<String, Integer> top = stack.peek();
                        for (var entry : cur.entrySet()) {
                            String name = entry.getKey();
                            int cnt = entry.getValue();
                            top.put(name, top.getOrDefault(name, 0) + cnt * num);
                        }
                    } else if (Character.isUpperCase(c)) {
                        int j = i + 1;
                        while (j < n && Character.isLowerCase(formula.charAt(j))) j++;
                        String name = formula.substring(i, j);
                        i = j;
                        int num = 0;
                        while (i < n && Character.isDigit(formula.charAt(i))) {
                            num = num * 10 + formula.charAt(i) - '0';
                            i++;
                        }
                        if (num == 0) num = 1;
                        stack.peek().put(name, stack.peek().getOrDefault(name, 0) + num);
                    }
                }
                Map<String, Integer> all = stack.pop();
                List<String> keys = new ArrayList<>(all.keySet());
                Collections.sort(keys);
                StringBuilder sb = new StringBuilder();
                for (String k : keys) {
                    sb.append(k);
                    int v = all.get(k);
                    if (v > 1) sb.append(v);
                }
                return sb.toString();
            }
        }


    }

    // 暴力枚举 判断一个数字是否是若干数量(数量>1)的连续正整数的和
    public class IsSumOfConsecutiveNumbers {

        public static boolean is1(int num) {
            for (int start = 1, sum; start <= num; start++) {
                sum = start;
                for (int j = start + 1; j <= num; j++) {
                    if (sum + j > num) {
                        break;
                    }
                    if (sum + j == num) {
                        return true;
                    }
                    sum += j;
                }
            }
            return false;
        }

        public static boolean is2(int num) {
            return (num & (num - 1)) != 0;
        }

        public static void main(String[] args) {
            for (int num = 1; num < 200; num++) {
                System.out.println(num + " : " + (is1(num) ? "T" : "F"));
            }
        }
    }

    // 可以用r、e、d三种字符拼接字符串，如果拼出来的字符串中
    // 有且仅有1个长度>=2的回文子串，那么这个字符串定义为"好串"
    // 返回长度为n的所有可能的字符串中，好串有多少个
    // 结果对 1000000007 取模， 1 <= n <= 10^9
    // 示例：
    // n = 1, 输出0
    // n = 2, 输出3
    // n = 3, 输出18
    public class RedPalindromeGoodStrings {

        // 暴力方法
        // 为了观察规律
        public static int num1(int n) {
            char[] path = new char[n];
            return f(path, 0);
        }

        public static int f(char[] path, int i) {
            if (i == path.length) {
                int cnt = 0;
                for (int l = 0; l < path.length; l++) {
                    for (int r = l + 1; r < path.length; r++) {
                        if (is(path, l, r)) {
                            cnt++;
                        }
                        if (cnt > 1) {
                            return 0;
                        }
                    }
                }
                return cnt == 1 ? 1 : 0;
            } else {
                // i正常位置
                int ans = 0;
                path[i] = 'r';
                ans += f(path, i + 1);
                path[i] = 'e';
                ans += f(path, i + 1);
                path[i] = 'd';
                ans += f(path, i + 1);
                return ans;
            }
        }

        public static boolean is(char[] s, int l, int r) {
            while (l < r) {
                if (s[l] != s[r]) {
                    return false;
                }
                l++;
                r--;
            }
            return true;
        }

        // 正式方法
        // 观察规律之后变成代码
        public static int num2(int n) {
            if (n == 1) {
                return 0;
            }
            if (n == 2) {
                return 3;
            }
            if (n == 3) {
                return 18;
            }
            return (int) (((long) 6 * (n + 1)) % 1000000007);
        }

        public static void main(String[] args) {
            for (int i = 1; i <= 10; i++) {
                System.out.println("长度为" + i + ", 答案:" + num1(i));
            }
        }

    }

    // TODO 全排列式DFS 现在有一个打怪类型的游戏，这个游戏是这样的，你有n个技能
    // 每一个技能会有一个伤害，
    // 同时若怪物小于等于一定的血量，则该技能可能造成双倍伤害
    // 每一个技能最多只能释放一次，已知怪物有m点血量
    // 现在想问你最少用几个技能能消灭掉他(血量小于等于0)
    // 技能的数量是n，怪物的血量是m
    // i号技能的伤害是x[i]，i号技能触发双倍伤害的血量最小值是y[i]
    // 1 <= n <= 10
    // 1 <= m、x[i]、y[i] <= 10^6
    // 测试链接 : https://www.nowcoder.com/practice/d88ef50f8dab4850be8cd4b95514bbbd
    // 请同学们务必参考如下代码中关于输入、输出的处理
    // 这是输入输出处理效率很高的写法
    // 提交以下的所有代码，并把主类名改成"Main"
    // 可以直接通过
    public class KillMonsterEverySkillUseOnce {

        public static int MAXN = 11;

        public static int[] kill = new int[MAXN];

        public static int[] blood = new int[MAXN];

        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            StreamTokenizer in = new StreamTokenizer(br);
            PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
            while (in.nextToken() != StreamTokenizer.TT_EOF) {
                int t = (int) in.nval;
                for (int i = 0; i < t; i++) {
                    in.nextToken();
                    int n = (int) in.nval;
                    in.nextToken();
                    int m = (int) in.nval;
                    for (int j = 0; j < n; j++) {
                        in.nextToken();
                        kill[j] = (int) in.nval;
                        in.nextToken();
                        blood[j] = (int) in.nval;
                    }
                    int ans = f(n, 0, m);
                    out.println(ans == Integer.MAX_VALUE ? -1 : ans);
                }
            }
            out.flush();
            br.close();
            out.close();
        }

        // kill[i]、blood[i]
        // n : 一共几个技能
        // i : 当前来到了第几号技能
        // r : 怪兽目前的剩余血量
        public static int f(int n, int i, int r) {
            if (r <= 0) {
                // 之前的决策已经让怪兽挂了！返回使用了多少个节能
                return i;
            }
            // r > 0
            if (i == n) {
                // 无效，之前的决策无效
                return Integer.MAX_VALUE;
            }
            // 返回至少需要几个技能可以将怪兽杀死
            int ans = Integer.MAX_VALUE;
            for (int j = i; j < n; j++) {
                swap(i, j);
                ans = Math.min(ans, f(n, i + 1, r - (r > blood[i] ? kill[i] : kill[i] * 2)));
                swap(i, j);
            }
            return ans;
        }

        // i号技能和j号技能，参数交换
        // j号技能要来到i位置，试一下
        public static void swap(int i, int j) {
            int tmp = kill[i];
            kill[i] = kill[j];
            kill[j] = tmp;
            tmp = blood[i];
            blood[i] = blood[j];
            blood[j] = tmp;
        }

    }

    // 超级回文数(java版)
    // 如果一个正整数自身是回文数，而且它也是一个回文数的平方，那么我们称这个数为超级回文数。
    // 现在，给定两个正整数 L 和 R （以字符串形式表示），
    // 返回包含在范围 [L, R] 中的超级回文数的数目。
    // 1 <= len(L) <= 18
    // 1 <= len(R) <= 18
    // L 和 R 是表示 [1, 10^18) 范围的整数的字符串
    public class SuperPalindromes {

        // [left, right]有多少超级回文数
        // 返回数量
        public static int superpalindromesInRange1(String left, String right) {
            long l = Long.valueOf(left);
            long r = Long.valueOf(right);
            // l....r  long
            // x根号，范围limit
            long limit = (long) Math.sqrt((double) r);
            // seed : 枚举量很小，10^18 -> 10^9 -> 10^5
            // seed : 奇数长度回文、偶数长度回文
            long seed = 1;
            // num : 根号x，num^2 -> x
            long num = 0;
            int ans = 0;
            do {
                //  seed生成偶数长度回文数字
                // 123 -> 123321
                num = evenEnlarge(seed);
                if (check(num * num, l, r)) {
                    ans++;
                }
                //  seed生成奇数长度回文数字
                // 123 -> 12321
                num = oddEnlarge(seed);
                if (check(num * num, l, r)) {
                    ans++;
                }
                // 123 -> 124 -> 125
                seed++;
            } while (num < limit);
            return ans;
        }

        // 根据种子扩充到偶数长度的回文数字并返回
        public static long evenEnlarge(long seed) {
            long ans = seed;
            while (seed != 0) {
                ans = ans * 10 + seed % 10;
                seed /= 10;
            }
            return ans;
        }

        // 根据种子扩充到奇数长度的回文数字并返回
        public static long oddEnlarge(long seed) {
            long ans = seed;
            seed /= 10;
            while (seed != 0) {
                ans = ans * 10 + seed % 10;
                seed /= 10;
            }
            return ans;
        }

        // 判断ans是不是属于[l,r]范围的回文数
        public static boolean check(long ans, long l, long r) {
            return ans >= l && ans <= r && isPalindrome(ans);
        }

        // 验证long类型的数字num，是不是回文数字
        public static boolean isPalindrome(long num) {
            long offset = 1;
            // 注意这么写是为了防止溢出
            while (num / offset >= 10) {
                offset *= 10;
            }
            // num    : 52725
            // offset : 10000
            // 首尾判断
            while (num != 0) {
                if (num / offset != num % 10) {
                    return false;
                }
                num = (num % offset) / 10;
                offset /= 100;
            }
            return true;
        }

        // 打表的方法
        // 必然最优解
        // 连二分都懒得用
        public static int superpalindromesInRange2(String left, String right) {
            long l = Long.parseLong(left);
            long r = Long.parseLong(right);
            int i = 0;
            for (; i < record.length; i++) {
                if (record[i] >= l) {
                    break;
                }
            }
            int j = record.length - 1;
            for (; j >= 0; j--) {
                if (record[j] <= r) {
                    break;
                }
            }
            return j - i + 1;
        }

        public static long[] record = new long[] {
                1L,
                4L,
                9L,
                121L,
                484L,
                10201L,
                12321L,
                14641L,
                40804L,
                44944L,
                1002001L,
                1234321L,
                4008004L,
                100020001L,
                102030201L,
                104060401L,
                121242121L,
                123454321L,
                125686521L,
                400080004L,
                404090404L,
                10000200001L,
                10221412201L,
                12102420121L,
                12345654321L,
                40000800004L,
                1000002000001L,
                1002003002001L,
                1004006004001L,
                1020304030201L,
                1022325232201L,
                1024348434201L,
                1210024200121L,
                1212225222121L,
                1214428244121L,
                1232346432321L,
                1234567654321L,
                4000008000004L,
                4004009004004L,
                100000020000001L,
                100220141022001L,
                102012040210201L,
                102234363432201L,
                121000242000121L,
                121242363242121L,
                123212464212321L,
                123456787654321L,
                400000080000004L,
                10000000200000001L,
                10002000300020001L,
                10004000600040001L,
                10020210401202001L,
                10022212521222001L,
                10024214841242001L,
                10201020402010201L,
                10203040504030201L,
                10205060806050201L,
                10221432623412201L,
                10223454745432201L,
                12100002420000121L,
                12102202520220121L,
                12104402820440121L,
                12122232623222121L,
                12124434743442121L,
                12321024642012321L,
                12323244744232321L,
                12343456865434321L,
                12345678987654321L,
                40000000800000004L,
                40004000900040004L,
                1000000002000000001L,
                1000220014100220001L,
                1002003004003002001L,
                1002223236323222001L,
                1020100204020010201L,
                1020322416142230201L,
                1022123226223212201L,
                1022345658565432201L,
                1210000024200000121L,
                1210242036302420121L,
                1212203226223022121L,
                1212445458545442121L,
                1232100246420012321L,
                1232344458544432321L,
                1234323468643234321L,
                4000000008000000004L
        };

        public static List<Long> collect() {
            long l = 1;
            long r = Long.MAX_VALUE;
            long limit = (long) Math.sqrt((double) r);
            long seed = 1;
            long enlarge = 0;
            ArrayList<Long> ans = new ArrayList<>();
            do {
                enlarge = evenEnlarge(seed);
                if (check(enlarge * enlarge, l, r)) {
                    ans.add(enlarge * enlarge);
                }
                enlarge = oddEnlarge(seed);
                if (check(enlarge * enlarge, l, r)) {
                    ans.add(enlarge * enlarge);
                }
                seed++;
            } while (enlarge < limit);
            ans.sort((a, b) -> a.compareTo(b));
            return ans;
        }

        public static void main(String[] args) {
            List<Long> ans = collect();
            for (long p : ans) {
                System.out.println(p + "L,");
            }
            System.out.println("size : " + ans.size());
        }

    }

    // 超级回文数中的一个小函数，本身也是一道题 : 判断一个数字是不是回文数
    public class IsPalindrome {

        public static boolean isPalindrome(int num) {
            if (num < 0) {
                return false;
            }
            int offset = 1;
            // 注意这么写是为了防止溢出
            while (num / offset >= 10) {
                offset *= 10;
            }
            // 首尾判断
            while (num != 0) {
                if (num / offset != num % 10) {
                    return false;
                }
                num = (num % offset) / 10;
                offset /= 100;
            }
            return true;
        }

    }





}
