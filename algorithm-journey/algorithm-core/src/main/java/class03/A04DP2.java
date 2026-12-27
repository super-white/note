package class03;

import java.io.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @Author: wlf
 * @Date: 2026/12/8 16:40
 * @Description:
 */
public class A04DP2 {

    // 最小路径和
    // 给定一个包含非负整数的 m x n 网格 grid
    // 请找出一条从左上角到右下角的路径，使得路径上的数字总和为最小。
    // 说明：每次只能向下或者向右移动一步。
    public class MinimumPathSum {

        // 暴力递归
        public static int minPathSum1(int[][] grid) {
            return f1(grid, grid.length - 1, grid[0].length - 1);
        }

        // 从(0,0)到(i,j)最小路径和
        // 一定每次只能向右或者向下
        public static int f1(int[][] grid, int i, int j) {
            if (i == 0 && j == 0) {
                return grid[0][0];
            }
            int up = Integer.MAX_VALUE;
            int left = Integer.MAX_VALUE;
            if (i - 1 >= 0) {
                up = f1(grid, i - 1, j);
            }
            if (j - 1 >= 0) {
                left = f1(grid, i, j - 1);
            }
            return grid[i][j] + Math.min(up, left);
        }

        // 记忆化搜索
        public static int minPathSum2(int[][] grid) {
            int n = grid.length;
            int m = grid[0].length;
            int[][] dp = new int[n][m];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    dp[i][j] = -1;
                }
            }
            return f2(grid, grid.length - 1, grid[0].length - 1, dp);
        }

        public static int f2(int[][] grid, int i, int j, int[][] dp) {
            if (dp[i][j] != -1) {
                return dp[i][j];
            }
            int ans;
            if (i == 0 && j == 0) {
                ans = grid[0][0];
            } else {
                int up = Integer.MAX_VALUE;
                int left = Integer.MAX_VALUE;
                if (i - 1 >= 0) {
                    up = f2(grid, i - 1, j, dp);
                }
                if (j - 1 >= 0) {
                    left = f2(grid, i, j - 1, dp);
                }
                ans = grid[i][j] + Math.min(up, left);
            }
            dp[i][j] = ans;
            return ans;
        }

        // 严格位置依赖的动态规划
        public static int minPathSum3(int[][] grid) {
            int n = grid.length;
            int m = grid[0].length;
            int[][] dp = new int[n][m];
            dp[0][0] = grid[0][0];
            for (int i = 1; i < n; i++) {
                dp[i][0] = dp[i - 1][0] + grid[i][0];
            }
            for (int j = 1; j < m; j++) {
                dp[0][j] = dp[0][j - 1] + grid[0][j];
            }
            for (int i = 1; i < n; i++) {
                for (int j = 1; j < m; j++) {
                    dp[i][j] = Math.min(dp[i - 1][j], dp[i][j - 1]) + grid[i][j];
                }
            }
            return dp[n - 1][m - 1];
        }

        // 严格位置依赖的动态规划 + 空间压缩技巧
        public static int minPathSum4(int[][] grid) {
            int n = grid.length;
            int m = grid[0].length;
            // 先让dp表，变成想象中的表的第0行的数据
            int[] dp = new int[m];
            dp[0] = grid[0][0];
            for (int j = 1; j < m; j++) {
                dp[j] = dp[j - 1] + grid[0][j];
            }
            for (int i = 1; i < n; i++) {
                // i = 1，dp表变成想象中二维表的第1行的数据
                // i = 2，dp表变成想象中二维表的第2行的数据
                // i = 3，dp表变成想象中二维表的第3行的数据
                // ...
                // i = n-1，dp表变成想象中二维表的第n-1行的数据
                dp[0] += grid[i][0];
                for (int j = 1; j < m; j++) {
                    dp[j] = Math.min(dp[j - 1], dp[j]) + grid[i][j];
                }
            }
            return dp[m - 1];
        }

    }

    // 单词搜索（无法改成动态规划）
    // 给定一个 m x n 二维字符网格 board 和一个字符串单词 word
    // 如果 word 存在于网格中，返回 true ；否则，返回 false 。
    // 单词必须按照字母顺序，通过相邻的单元格内的字母构成
    // 其中"相邻"单元格是那些水平相邻或垂直相邻的单元格
    // 同一个单元格内的字母不允许被重复使用
    public class WordSearch {

        public static boolean exist(char[][] board, String word) {
            char[] w = word.toCharArray();
            for (int i = 0; i < board.length; i++) {
                for (int j = 0; j < board[0].length; j++) {
                    if (f(board, i, j, w, 0)) {
                        return true;
                    }
                }
            }
            return false;
        }

        // 因为board会改其中的字符
        // 用来标记哪些字符无法再用
        // 带路径的递归无法改成动态规划或者说没必要
        // 从(i,j)出发，来到w[k]，请问后续能不能把word走出来w[k...]
        public static boolean f(char[][] b, int i, int j, char[] w, int k) {
            if (k == w.length) {
                return true;
            }
            if (i < 0 || i == b.length || j < 0 || j == b[0].length || b[i][j] != w[k]) {
                return false;
            }
            // 不越界，b[i][j] == w[k]
            char tmp = b[i][j];
            b[i][j] = 0;
            boolean ans = f(b, i - 1, j, w, k + 1)
                    || f(b, i + 1, j, w, k + 1)
                    || f(b, i, j - 1, w, k + 1)
                    || f(b, i, j + 1, w, k + 1);
            b[i][j] = tmp;
            return ans;
        }

    }

    // 最长公共子序列
    // 给定两个字符串text1和text2
    // 返回这两个字符串的最长 公共子序列 的长度
    // 如果不存在公共子序列，返回0
    // 两个字符串的 公共子序列 是这两个字符串所共同拥有的子序列
    public class LongestCommonSubsequence {

        public static int longestCommonSubsequence1(String str1, String str2) {
            char[] s1 = str1.toCharArray();
            char[] s2 = str2.toCharArray();
            int n = s1.length;
            int m = s2.length;
            return f1(s1, s2, n - 1, m - 1);
        }

        // s1[0....i1]与s2[0....i2]最长公共子序列长度
        public static int f1(char[] s1, char[] s2, int i1, int i2) {
            if (i1 < 0 || i2 < 0) {
                return 0;
            }
            int p1 = f1(s1, s2, i1 - 1, i2 - 1);
            int p2 = f1(s1, s2, i1 - 1, i2);
            int p3 = f1(s1, s2, i1, i2 - 1);
            int p4 = s1[i1] == s2[i2] ? (p1 + 1) : 0;
            return Math.max(Math.max(p1, p2), Math.max(p3, p4));
        }

        // 为了避免很多边界讨论
        // 很多时候往往不用下标来定义尝试，而是用长度来定义尝试
        // 因为长度最短是0，而下标越界的话讨论起来就比较麻烦
        public static int longestCommonSubsequence2(String str1, String str2) {
            char[] s1 = str1.toCharArray();
            char[] s2 = str2.toCharArray();
            int n = s1.length;
            int m = s2.length;
            return f2(s1, s2, n, m);
        }

        // s1[前缀长度为len1]对应s2[前缀长度为len2]
        // 最长公共子序列长度
        public static int f2(char[] s1, char[] s2, int len1, int len2) {
            if (len1 == 0 || len2 == 0) {
                return 0;
            }
            int ans;
            if (s1[len1 - 1] == s2[len2 - 1]) {
                ans = f2(s1, s2, len1 - 1, len2 - 1) + 1;
            } else {
                ans = Math.max(f2(s1, s2, len1 - 1, len2), f2(s1, s2, len1, len2 - 1));
            }
            return ans;
        }

        // 记忆化搜索
        public static int longestCommonSubsequence3(String str1, String str2) {
            char[] s1 = str1.toCharArray();
            char[] s2 = str2.toCharArray();
            int n = s1.length;
            int m = s2.length;
            int[][] dp = new int[n + 1][m + 1];
            for (int i = 0; i <= n; i++) {
                for (int j = 0; j <= m; j++) {
                    dp[i][j] = -1;
                }
            }
            // Arrays.fill() 只能用于一维数组
            return f3(s1, s2, n, m, dp);
        }

        public static int f3(char[] s1, char[] s2, int len1, int len2, int[][] dp) {
            if (len1 == 0 || len2 == 0) {
                return 0;
            }
            if (dp[len1][len2] != -1) {
                return dp[len1][len2];
            }
            int ans;
            if (s1[len1 - 1] == s2[len2 - 1]) {
                ans = f3(s1, s2, len1 - 1, len2 - 1, dp) + 1;
            } else {
                ans = Math.max(f3(s1, s2, len1 - 1, len2, dp), f3(s1, s2, len1, len2 - 1, dp));
            }
            dp[len1][len2] = ans;
            return ans;
        }

        // 严格位置依赖的动态规划
        public static int longestCommonSubsequence4(String str1, String str2) {
            char[] s1 = str1.toCharArray();
            char[] s2 = str2.toCharArray();
            int n = s1.length;
            int m = s2.length;
            int[][] dp = new int[n + 1][m + 1];
            for (int len1 = 1; len1 <= n; len1++) {
                for (int len2 = 1; len2 <= m; len2++) {
                    if (s1[len1 - 1] == s2[len2 - 1]) {
                        dp[len1][len2] = 1 + dp[len1 - 1][len2 - 1];
                    } else {
                        dp[len1][len2] = Math.max(dp[len1 - 1][len2], dp[len1][len2 - 1]);
                    }
                }
            }
            return dp[n][m];
        }

        // 严格位置依赖的动态规划 + 空间压缩
        public static int longestCommonSubsequence5(String str1, String str2) {
            char[] s1, s2;
            if (str1.length() >= str2.length()) {
                s1 = str1.toCharArray();
                s2 = str2.toCharArray();
            } else {
                s1 = str2.toCharArray();
                s2 = str1.toCharArray();
            }
            int n = s1.length;
            int m = s2.length;
            int[] dp = new int[m + 1];
            for (int len1 = 1; len1 <= n; len1++) {
                int leftUp = 0, backup;
                for (int len2 = 1; len2 <= m; len2++) {
                    backup = dp[len2];
                    if (s1[len1 - 1] == s2[len2 - 1]) {
                        dp[len2] = 1 + leftUp;
                    } else {
                        dp[len2] = Math.max(dp[len2], dp[len2 - 1]);
                    }
                    leftUp = backup;
                }
            }
            return dp[m];
        }

    }

    // 最长回文子序列
    // 给你一个字符串 s ，找出其中最长的回文子序列，并返回该序列的长度
    public class LongestPalindromicSubsequence {

        // 最长回文子序列问题可以转化成最长公共子序列问题
        // 不过这里讲述区间动态规划的思路
        // 区间dp还会有单独的视频做详细讲述
        public static int longestPalindromeSubseq1(String str) {
            char[] s = str.toCharArray();
            int n = s.length;
            return f1(s, 0, n - 1);
        }

        // s[l...r]最长回文子序列长度
        // l <= r
        public static int f1(char[] s, int l, int r) {
            if (l == r) {
                return 1;
            }
            if (l + 1 == r) {
                return s[l] == s[r] ? 2 : 1;
            }
            if (s[l] == s[r]) {
                return 2 + f1(s, l + 1, r - 1);
            } else {
                return Math.max(f1(s, l + 1, r), f1(s, l, r - 1));
            }
        }

        public static int longestPalindromeSubseq2(String str) {
            char[] s = str.toCharArray();
            int n = s.length;
            int[][] dp = new int[n][n];
            return f2(s, 0, n - 1, dp);
        }

        public static int f2(char[] s, int l, int r, int[][] dp) {
            if (l == r) {
                return 1;
            }
            if (l + 1 == r) {
                return s[l] == s[r] ? 2 : 1;
            }
            if (dp[l][r] != 0) {
                return dp[l][r];
            }
            int ans;
            if (s[l] == s[r]) {
                ans = 2 + f2(s, l + 1, r - 1, dp);
            } else {
                ans = Math.max(f2(s, l + 1, r, dp), f2(s, l, r - 1, dp));
            }
            dp[l][r] = ans;
            return ans;
        }

        public static int longestPalindromeSubseq3(String str) {
            char[] s = str.toCharArray();
            int n = s.length;
            int[][] dp = new int[n][n];
            for (int l = n - 1; l >= 0; l--) {
                dp[l][l] = 1;
                if (l + 1 < n) {
                    dp[l][l + 1] = s[l] == s[l + 1] ? 2 : 1;
                }
                for (int r = l + 2; r < n; r++) {
                    if (s[l] == s[r]) {
                        dp[l][r] = 2 + dp[l + 1][r - 1];
                    } else {
                        dp[l][r] = Math.max(dp[l + 1][r], dp[l][r - 1]);
                    }
                }
            }
            return dp[0][n - 1];
        }

        public static int longestPalindromeSubseq4(String str) {
            char[] s = str.toCharArray();
            int n = s.length;
            int[] dp = new int[n];
            for (int l = n - 1, leftDown = 0, backup; l >= 0; l--) {
                // dp[l] : 想象中的dp[l][l]
                dp[l] = 1;
                if (l + 1 < n) {
                    leftDown = dp[l + 1];
                    // dp[l+1] : 想象中的dp[l][l+1]
                    dp[l + 1] = s[l] == s[l + 1] ? 2 : 1;
                }
                for (int r = l + 2; r < n; r++) {
                    backup = dp[r];
                    if (s[l] == s[r]) {
                        dp[r] = 2 + leftDown;
                    } else {
                        dp[r] = Math.max(dp[r], dp[r - 1]);
                    }
                    leftDown = backup;
                }
            }
            return dp[n - 1];
        }

    }

    // 节点数为n高度不大于m的二叉树个数
    // 现在有n个节点，计算出有多少个不同结构的二叉树
    // 满足节点个数为n且树的高度不超过m的方案
    // 因为答案很大，所以答案需要模上1000000007后输出
    // 请同学们务必参考如下代码中关于输入、输出的处理
    // 这是输入输出处理效率很高的写法
    // 提交以下所有代码，把主类名改成Main，可以直接通过
    public class NodenHeightNotLargerThanm {

        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            StreamTokenizer in = new StreamTokenizer(br);
            PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
            while (in.nextToken() != StreamTokenizer.TT_EOF) {
                int n = (int) in.nval;
                in.nextToken();
                int m = (int) in.nval;
                out.println(compute3(n, m));
            }
            out.flush();
            out.close();
            br.close();
        }

        public static int MAXN = 51;

        public static int MOD = 1000000007;

        // 记忆化搜索
        public static long[][] dp1 = new long[MAXN][MAXN];

        static {
            for (int i = 0; i < MAXN; i++) {
                for (int j = 0; j < MAXN; j++) {
                    dp1[i][j] = -1;
                }
            }
        }

        // 二叉树节点数为n
        // 高度不能超过m
        // 结构数返回
        // 记忆化搜索
        public static int compute1(int n, int m) {
            if (n == 0) {
                return 1;
            }
            // n > 0
            if (m == 0) {
                return 0;
            }
            if (dp1[n][m] != -1) {
                return (int) dp1[n][m];
            }
            long ans = 0;
            // n个点，头占掉1个
            for (int k = 0; k < n; k++) {
                // 一共n个节点，头节点已经占用了1个名额
                // 如果左树占用k个，那么右树就占用i-k-1个
                ans = (ans + ((long) compute1(k, m - 1) * compute1(n - k - 1, m - 1)) % MOD) % MOD;
            }
            dp1[n][m] = ans;
            return (int) ans;
        }

        // 严格位置依赖的动态规划
        public static long[][] dp2 = new long[MAXN][MAXN];

        public static int compute2(int n, int m) {
            for (int j = 0; j <= m; j++) {
                dp2[0][j] = 1;
            }
            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= m; j++) {
                    dp2[i][j] = 0;
                    for (int k = 0; k < i; k++) {
                        // 一共i个节点，头节点已经占用了1个名额
                        // 如果左树占用k个，那么右树就占用i-k-1个
                        dp2[i][j] = (dp2[i][j] + dp2[k][j - 1] * dp2[i - k - 1][j - 1] % MOD) % MOD;
                    }
                }
            }
            return (int) dp2[n][m];
        }

        // 空间压缩
        public static long[] dp3 = new long[MAXN];

        public static int compute3(int n, int m) {
            dp3[0] = 1;
            for (int i = 1; i <= n; i++) {
                dp3[i] = 0;
            }
            for (int j = 1; j <= m; j++) {
                // 根据依赖，一定要先枚举列
                for (int i = n; i >= 1; i--) {
                    // 再枚举行，而且i不需要到达0，i>=1即可
                    dp3[i] = 0;
                    for (int k = 0; k < i; k++) {
                        // 枚举
                        dp3[i] = (dp3[i] + dp3[k] * dp3[i - k - 1] % MOD) % MOD;
                    }
                }
            }
            return (int) dp3[n];
        }

    }

    // 矩阵中的最长递增路径
    // 给定一个 m x n 整数矩阵 matrix ，找出其中 最长递增路径 的长度
    // 对于每个单元格，你可以往上，下，左，右四个方向移动
    // 你 不能 在 对角线 方向上移动或移动到 边界外（即不允许环绕）
    public class LongestIncreasingPath {

        public static int longestIncreasingPath1(int[][] grid) {
            int ans = 0;
            for (int i = 0; i < grid.length; i++) {
                for (int j = 0; j < grid[0].length; j++) {
                    ans = Math.max(ans, f1(grid, i, j));
                }
            }
            return ans;
        }

        // 从(i,j)出发，能走出来多长的递增路径，返回最长长度
        public static int f1(int[][] grid, int i, int j) {
            int next = 0;
            if (i > 0 && grid[i][j] < grid[i - 1][j]) {
                next = Math.max(next, f1(grid, i - 1, j));
            }
            if (i + 1 < grid.length && grid[i][j] < grid[i + 1][j]) {
                next = Math.max(next, f1(grid, i + 1, j));
            }
            if (j > 0 && grid[i][j] < grid[i][j - 1]) {
                next = Math.max(next, f1(grid, i, j - 1));
            }
            if (j + 1 < grid[0].length && grid[i][j] < grid[i][j + 1]) {
                next = Math.max(next, f1(grid, i, j + 1));
            }
            return next + 1;
        }

        public static int longestIncreasingPath2(int[][] grid) {
            int n = grid.length;
            int m = grid[0].length;
            int[][] dp = new int[n][m];
            int ans = 0;
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    ans = Math.max(ans, f2(grid, i, j, dp));
                }
            }
            return ans;
        }

        public static int f2(int[][] grid, int i, int j, int[][] dp) {
            if (dp[i][j] != 0) {
                return dp[i][j];
            }
            int next = 0;
            if (i > 0 && grid[i][j] < grid[i - 1][j]) {
                next = Math.max(next, f2(grid, i - 1, j, dp));
            }
            if (i + 1 < grid.length && grid[i][j] < grid[i + 1][j]) {
                next = Math.max(next, f2(grid, i + 1, j, dp));
            }
            if (j > 0 && grid[i][j] < grid[i][j - 1]) {
                next = Math.max(next, f2(grid, i, j - 1, dp));
            }
            if (j + 1 < grid[0].length && grid[i][j] < grid[i][j + 1]) {
                next = Math.max(next, f2(grid, i, j + 1, dp));
            }
            dp[i][j] = next + 1;
            return next + 1;
        }

    }

    // 不同的子序列
    // 给你两个字符串s和t ，统计并返回在s的子序列中t出现的个数
    // 答案对 1000000007 取模
    public class DistinctSubsequences {

        // 已经展示太多次从递归到动态规划了
        // 直接写动态规划吧
        public static int numDistinct1(String str, String target) {
            char[] s = str.toCharArray();
            char[] t = target.toCharArray();
            int n = s.length;
            int m = t.length;
            // dp[i][j] :
            // s[前缀长度为i]的所有子序列中，有多少个子序列等于t[前缀长度为j]
            int[][] dp = new int[n + 1][m + 1];
            for (int i = 0; i <= n; i++) {
                dp[i][0] = 1;
            }
            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= m; j++) {
                    dp[i][j] = dp[i - 1][j];
                    if (s[i - 1] == t[j - 1]) {
                        dp[i][j] += dp[i - 1][j - 1];
                    }
                }
            }
            return dp[n][m];
        }

        // 空间压缩
        public static int numDistinct2(String str, String target) {
            char[] s = str.toCharArray();
            char[] t = target.toCharArray();
            int n = s.length;
            int m = t.length;
            int[] dp = new int[m + 1];
            dp[0] = 1;
            for (int i = 1; i <= n; i++) {
                for (int j = m; j >= 1; j--) {
                    if (s[i - 1] == t[j - 1]) {
                        dp[j] += dp[j - 1];
                    }
                }
            }
            return dp[m];
        }

        // 本题说了要取模，所以增加取模的逻辑
        public static int numDistinct3(String str, String target) {
            int mod = 1000000007;
            char[] s = str.toCharArray();
            char[] t = target.toCharArray();
            int n = s.length;
            int m = t.length;
            int[] dp = new int[m + 1];
            dp[0] = 1;
            for (int i = 1; i <= n; i++) {
                for (int j = m; j >= 1; j--) {
                    if (s[i - 1] == t[j - 1]) {
                        dp[j] = (dp[j] + dp[j - 1]) % mod;
                    }
                }
            }
            return dp[m];
        }

    }

    // 编辑距离
    // 给你两个单词 word1 和 word2
    // 请返回将 word1 转换成 word2 所使用的最少代价
    // 你可以对一个单词进行如下三种操作：
    // 插入一个字符，代价a
    // 删除一个字符，代价b
    // 替换一个字符，代价c
    public class EditDistance {

        // 已经展示太多次从递归到动态规划了
        // 直接写动态规划吧
        public int minDistance(String word1, String word2) {
            return editDistance2(word1, word2, 1, 1, 1);
        }

        // 原初尝试版
        // a : str1中插入1个字符的代价
        // b : str1中删除1个字符的代价
        // c : str1中改变1个字符的代价
        // 返回从str1转化成str2的最低代价
        public static int editDistance1(String str1, String str2, int a, int b, int c) {
            char[] s1 = str1.toCharArray();
            char[] s2 = str2.toCharArray();
            int n = s1.length;
            int m = s2.length;
            // dp[i][j] :
            // s1[前缀长度为i]想变成s2[前缀长度为j]，至少付出多少代价
            int[][] dp = new int[n + 1][m + 1];
            for (int i = 1; i <= n; i++) {
                dp[i][0] = i * b;
            }
            for (int j = 1; j <= m; j++) {
                dp[0][j] = j * a;
            }
            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= m; j++) {
                    int p1 = Integer.MAX_VALUE;
                    if (s1[i - 1] == s2[j - 1]) {
                        p1 = dp[i - 1][j - 1];
                    }
                    int p2 = Integer.MAX_VALUE;
                    if (s1[i - 1] != s2[j - 1]) {
                        p2 = dp[i - 1][j - 1] + c;
                    }
                    int p3 = dp[i][j - 1] + a;
                    int p4 = dp[i - 1][j] + b;
                    dp[i][j] = Math.min(Math.min(p1, p2), Math.min(p3, p4));
                }
            }
            return dp[n][m];
        }

        // 枚举小优化版
        // a : str1中插入1个字符的代价
        // b : str1中删除1个字符的代价
        // c : str1中改变1个字符的代价
        // 返回从str1转化成str2的最低代价
        public static int editDistance2(String str1, String str2, int a, int b, int c) {
            char[] s1 = str1.toCharArray();
            char[] s2 = str2.toCharArray();
            int n = s1.length;
            int m = s2.length;
            // dp[i][j] :
            // s1[前缀长度为i]想变成s2[前缀长度为j]，至少付出多少代价
            int[][] dp = new int[n + 1][m + 1];
            for (int i = 1; i <= n; i++) {
                dp[i][0] = i * b;
            }
            for (int j = 1; j <= m; j++) {
                dp[0][j] = j * a;
            }
            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= m; j++) {
                    if (s1[i - 1] == s2[j - 1]) {
                        dp[i][j] = dp[i - 1][j - 1];
                    } else {
                        dp[i][j] = Math.min(Math.min(dp[i - 1][j] + b, dp[i][j - 1] + a), dp[i - 1][j - 1] + c);
                    }
                }
            }
            return dp[n][m];
        }

        // 空间压缩
        public static int editDistance3(String str1, String str2, int a, int b, int c) {
            char[] s1 = str1.toCharArray();
            char[] s2 = str2.toCharArray();
            int n = s1.length;
            int m = s2.length;
            int[] dp = new int[m + 1];
            for (int j = 1; j <= m; j++) {
                dp[j] = j * a;
            }
            for (int i = 1, leftUp, backUp; i <= n; i++) {
                leftUp = (i - 1) * b;
                dp[0] = i * b;
                for (int j = 1; j <= m; j++) {
                    backUp = dp[j];
                    if (s1[i - 1] == s2[j - 1]) {
                        dp[j] = leftUp;
                    } else {
                        dp[j] = Math.min(Math.min(dp[j] + b, dp[j - 1] + a), leftUp + c);
                    }
                    leftUp = backUp;
                }
            }
            return dp[m];
        }

    }

    // 交错字符串
    // 给定三个字符串 s1、s2、s3
    // 请帮忙验证s3是否由s1和s2交错组成
    public class InterleavingString {

        // 已经展示太多次从递归到动态规划了
        // 直接写动态规划吧
        public static boolean isInterleave1(String str1, String str2, String str3) {
            if (str1.length() + str2.length() != str3.length()) {
                return false;
            }
            char[] s1 = str1.toCharArray();
            char[] s2 = str2.toCharArray();
            char[] s3 = str3.toCharArray();
            int n = s1.length;
            int m = s2.length;
            // dp[i][j]:
            // s1[前缀长度为i]和s2[前缀长度为j]，能否交错组成出s3[前缀长度为i+j]
            boolean[][] dp = new boolean[n + 1][m + 1];
            dp[0][0] = true;
            for (int i = 1; i <= n; i++) {
                if (s1[i - 1] != s3[i - 1]) {
                    break;
                }
                dp[i][0] = true;
            }
            for (int j = 1; j <= m; j++) {
                if (s2[j - 1] != s3[j - 1]) {
                    break;
                }
                dp[0][j] = true;
            }
            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= m; j++) {
                    dp[i][j] = (s1[i - 1] == s3[i + j - 1] && dp[i - 1][j]) || (s2[j - 1] == s3[i + j - 1] && dp[i][j - 1]);
                }
            }
            return dp[n][m];
        }

        // 空间压缩
        public static boolean isInterleave2(String str1, String str2, String str3) {
            if (str1.length() + str2.length() != str3.length()) {
                return false;
            }
            char[] s1 = str1.toCharArray();
            char[] s2 = str2.toCharArray();
            char[] s3 = str3.toCharArray();
            int n = s1.length;
            int m = s2.length;
            boolean[] dp = new boolean[m + 1];
            dp[0] = true;
            for (int j = 1; j <= m; j++) {
                if (s2[j - 1] != s3[j - 1]) {
                    break;
                }
                dp[j] = true;
            }
            for (int i = 1; i <= n; i++) {
                dp[0] = s1[i - 1] == s3[i - 1] && dp[0];
                for (int j = 1; j <= m; j++) {
                    dp[j] = (s1[i - 1] == s3[i + j - 1] && dp[j]) || (s2[j - 1] == s3[i + j - 1] && dp[j - 1]);
                }
            }
            return dp[m];
        }

    }

    // 有效涂色问题
    // 给定n、m两个参数
    // 一共有n个格子，每个格子可以涂上一种颜色，颜色在m种里选
    // 当涂满n个格子，并且m种颜色都使用了，叫一种有效方法
    // 求一共有多少种有效的涂色方法
    // 1 <= n, m <= 5000
    // 结果比较大请 % 1000000007 之后返回
    // 对数器验证
    public class FillCellsUseAllColorsWays {

        // 暴力方法
        // 为了验证
        public static int ways1(int n, int m) {
            return f(new int[n], new boolean[m + 1], 0, n, m);
        }

        // 把所有填色的方法暴力枚举
        // 然后一个一个验证是否有效
        // 这是一个带路径的递归
        // 无法改成动态规划
        public static int f(int[] path, boolean[] set, int i, int n, int m) {
            if (i == n) {
                Arrays.fill(set, false);
                int colors = 0;
                for (int c : path) {
                    if (!set[c]) {
                        set[c] = true;
                        colors++;
                    }
                }
                return colors == m ? 1 : 0;
            } else {
                int ans = 0;
                for (int j = 1; j <= m; j++) {
                    path[i] = j;
                    ans += f(path, set, i + 1, n, m);
                }
                return ans;
            }
        }

        // 正式方法
        // 时间复杂度O(n * m)
        // 已经展示太多次从递归到动态规划了
        // 直接写动态规划吧
        // 也不做空间压缩了，因为千篇一律
        public static int MAXN = 5001;

        public static int[][] dp = new int[MAXN][MAXN];

        public static int mod = 1000000007;

        public static int ways2(int n, int m) {
            // dp[i][j]:
            // 一共有m种颜色
            // 前i个格子涂满j种颜色的方法数
            for (int i = 1; i <= n; i++) {
                dp[i][1] = m;
            }
            for (int i = 2; i <= n; i++) {
                for (int j = 2; j <= m; j++) {
                    dp[i][j] = (int) (((long) dp[i - 1][j] * j) % mod);
                    dp[i][j] = (int) ((((long) dp[i - 1][j - 1] * (m - j + 1)) + dp[i][j]) % mod);
                }
            }
            return dp[n][m];
        }

        public static void main(String[] args) {
            // 测试的数据量比较小
            // 那是因为数据量大了，暴力方法过不了
            // 但是这个数据量足够说明正式方法是正确的
            int N = 9;
            int M = 9;
            System.out.println("功能测试开始");
            for (int n = 1; n <= N; n++) {
                for (int m = 1; m <= M; m++) {
                    int ans1 = ways1(n, m);
                    int ans2 = ways2(n, m);
                    if (ans1 != ans2) {
                        System.out.println("出错了!");
                    }
                }
            }
            System.out.println("功能测试结束");

            System.out.println("性能测试开始");
            int n = 5000;
            int m = 4877;
            System.out.println("n : " + n);
            System.out.println("m : " + m);
            long start = System.currentTimeMillis();
            int ans = ways2(n, m);
            long end = System.currentTimeMillis();
            System.out.println("取模之后的结果 : " + ans);
            System.out.println("运行时间 : " + (end - start) + " 毫秒");
            System.out.println("性能测试结束");
        }

    }

    // 删除至少几个字符可以变成另一个字符串的子串
    // 给定两个字符串s1和s2
    // 返回s1至少删除多少字符可以成为s2的子串
    // 对数器验证
    public class MinimumDeleteBecomeSubstring {

        // 暴力方法
        // 为了验证
        public static int minDelete1(String s1, String s2) {
            List<String> list = new ArrayList<>();
            f(s1.toCharArray(), 0, "", list);
            // 排序 : 长度大的子序列先考虑
            // 因为如果长度大的子序列是s2的子串
            // 那么需要删掉的字符数量 = s1的长度 - s1子序列长度
            // 子序列长度越大，需要删掉的字符数量就越少
            // 所以长度大的子序列先考虑
            list.sort((a, b) -> b.length() - a.length());
            for (String str : list) {
                if (s2.indexOf(str) != -1) {
                    // 检查s2中，是否包含当前的s1子序列str
                    return s1.length() - str.length();
                }
            }
            return s1.length();
        }

        // 生成s1字符串的所有子序列串
        public static void f(char[] s1, int i, String path, List<String> list) {
            if (i == s1.length) {
                list.add(path);
            } else {
                f(s1, i + 1, path, list);
                f(s1, i + 1, path + s1[i], list);
            }
        }

        // 正式方法，动态规划
        // 已经展示太多次从递归到动态规划了
        // 直接写动态规划吧
        // 也不做空间压缩了，因为千篇一律
        // 有兴趣的同学自己试试
        public static int minDelete2(String str1, String str2) {
            char[] s1 = str1.toCharArray();
            char[] s2 = str2.toCharArray();
            int n = s1.length;
            int m = s2.length;
            // dp[len1][len2] :
            // s1[前缀长度为i]至少删除多少字符，可以变成s2[前缀长度为j]的任意后缀串
            int[][] dp = new int[n + 1][m + 1];
            for (int i = 1; i <= n; i++) {
                dp[i][0] = i;
                for (int j = 1; j <= m; j++) {
                    if (s1[i - 1] == s2[j - 1]) {
                        dp[i][j] = dp[i - 1][j - 1];
                    } else {
                        dp[i][j] = dp[i - 1][j] + 1;
                    }
                }
            }
            int ans = Integer.MAX_VALUE;
            for (int j = 0; j <= m; j++) {
                ans = Math.min(ans, dp[n][j]);
            }
            return ans;
        }

        // 为了验证
        // 生成长度为n，有v种字符的随机字符串
        public static String randomString(int n, int v) {
            char[] ans = new char[n];
            for (int i = 0; i < n; i++) {
                ans[i] = (char) ('a' + (int) (Math.random() * v));
            }
            return String.valueOf(ans);
        }

        // 为了验证
        // 对数器
        public static void main(String[] args) {
            // 测试的数据量比较小
            // 那是因为数据量大了，暴力方法过不了
            // 但是这个数据量足够说明正式方法是正确的
            int n = 12;
            int v = 3;
            int testTime = 20000;
            System.out.println("测试开始");
            for (int i = 0; i < testTime; i++) {
                int len1 = (int) (Math.random() * n) + 1;
                int len2 = (int) (Math.random() * n) + 1;
                String s1 = randomString(len1, v);
                String s2 = randomString(len2, v);
                int ans1 = minDelete1(s1, s2);
                int ans2 = minDelete2(s1, s2);
                if (ans1 != ans2) {
                    System.out.println("出错了!");
                }
            }
            System.out.println("测试结束");
        }

    }

    // 一和零(多维费用背包)
    // 给你一个二进制字符串数组 strs 和两个整数 m 和 n
    // 请你找出并返回 strs 的最大子集的长度
    // 该子集中 最多 有 m 个 0 和 n 个 1
    // 如果 x 的所有元素也是 y 的元素，集合 x 是集合 y 的 子集
    public class Code01_OnesAndZeroes {

        public static int zeros, ones;

        // 统计一个字符串中0的1的数量
        // 0的数量赋值给全局变量zeros
        // 1的数量赋值给全局变量ones
        public static void zerosAndOnes(String str) {
            zeros = 0;
            ones = 0;
            for (int i = 0; i < str.length(); i++) {
                if (str.charAt(i) == '0') {
                    zeros++;
                } else {
                    ones++;
                }
            }
        }

        public static int findMaxForm1(String[] strs, int m, int n) {
            return f1(strs, 0, m, n);
        }

        // strs[i....]自由选择，希望零的数量不超过z、一的数量不超过o
        // 最多能选多少个字符串
        public static int f1(String[] strs, int i, int z, int o) {
            if (i == strs.length) {
                // 没有字符串了
                return 0;
            }
            // 不使用当前的strs[i]字符串
            int p1 = f1(strs, i + 1, z, o);
            // 使用当前的strs[i]字符串
            int p2 = 0;
            zerosAndOnes(strs[i]);
            if (zeros <= z && ones <= o) {
                p2 = 1 + f1(strs, i + 1, z - zeros, o - ones);
            }
            return Math.max(p1, p2);
        }

        // 记忆化搜索
        public static int findMaxForm2(String[] strs, int m, int n) {
            int[][][] dp = new int[strs.length][m + 1][n + 1];
            for (int i = 0; i < strs.length; i++) {
                for (int z = 0; z <= m; z++) {
                    for (int o = 0; o <= n; o++) {
                        dp[i][z][o] = -1;
                    }
                }
            }
            return f2(strs, 0, m, n, dp);
        }

        public static int f2(String[] strs, int i, int z, int o, int[][][] dp) {
            if (i == strs.length) {
                return 0;
            }
            if (dp[i][z][o] != -1) {
                return dp[i][z][o];
            }
            int p1 = f2(strs, i + 1, z, o, dp);
            int p2 = 0;
            zerosAndOnes(strs[i]);
            if (zeros <= z && ones <= o) {
                p2 = 1 + f2(strs, i + 1, z - zeros, o - ones, dp);
            }
            int ans = Math.max(p1, p2);
            dp[i][z][o] = ans;
            return ans;
        }

        public static int findMaxForm3(String[] strs, int m, int n) {
            int len = strs.length;
            int[][][] dp = new int[len + 1][m + 1][n + 1];
            for (int i = len - 1; i >= 0; i--) {
                zerosAndOnes(strs[i]);
                for (int z = 0, p1, p2; z <= m; z++) {
                    for (int o = 0; o <= n; o++) {
                        p1 = dp[i + 1][z][o];
                        p2 = 0;
                        if (zeros <= z && ones <= o) {
                            p2 = 1 + dp[i + 1][z - zeros][o - ones];
                        }
                        dp[i][z][o] = Math.max(p1, p2);
                    }
                }
            }
            return dp[0][m][n];
        }

        public static int findMaxForm4(String[] strs, int m, int n) {
            // 代表i == len
            int[][] dp = new int[m + 1][n + 1];
            for (String s : strs) {
                // 每个字符串逐渐遍历即可
                // 更新每一层的表
                // 和之前的遍历没有区别
                zerosAndOnes(s);
                for (int z = m; z >= zeros; z--) {
                    for (int o = n; o >= ones; o--) {
                        dp[z][o] = Math.max(dp[z][o], 1 + dp[z - zeros][o - ones]);
                    }
                }
            }
            return dp[m][n];
        }
    }

    //TODO 子序列累加和必须被7整除的最大累加和
    // 给定一个非负数组nums，
    // 可以任意选择数字组成子序列，但是子序列的累加和必须被7整除
    // 返回最大累加和
    // 对数器验证
    public class MaxSumDividedBy7 {

        // 暴力方法
        // 为了验证
        public static int maxSum1(int[] nums) {
            // nums形成的所有子序列的累加和都求出来
            // 其中%7==0的那些累加和中，返回最大的
            // 就是如下f函数的功能
            return f(nums, 0, 0);
        }

        public static int f(int[] nums, int i, int s) {
            if (i == nums.length) {
                return s % 7 == 0 ? s : 0;
            }
            return Math.max(f(nums, i + 1, s), f(nums, i + 1, s + nums[i]));
        }

        // 正式方法
        // 时间复杂度O(n)
        public static int maxSum2(int[] nums) {
            int n = nums.length;
            // dp[i][j] : nums[0...i-1]
            // nums前i个数形成的子序列一定要做到，子序列累加和%7 == j
            // 这样的子序列最大累加和是多少
            // 注意 : dp[i][j] == -1代表不存在这样的子序列
            int[][] dp = new int[n + 1][7];
            dp[0][0] = 0;
            for (int j = 1; j < 7; j++) {
                dp[0][j] = -1;
            }
            for (int i = 1, x, cur, need; i <= n; i++) {
                x = nums[i - 1];
                cur = nums[i - 1] % 7;
                for (int j = 0; j < 7; j++) {
                    dp[i][j] = dp[i - 1][j];
                    // 这里求need是核心
                    need = cur <= j ? (j - cur) : (j - cur + 7);
                    // 或者如下这种写法也对
                    // need = (7 + j - cur) % 7;
                    if (dp[i - 1][need] != -1) {
                        dp[i][j] = Math.max(dp[i][j], dp[i - 1][need] + x);
                    }
                }
            }
            return dp[n][0];
        }

        // 为了测试
        // 生成随机数组
        public static int[] randomArray(int n, int v) {
            int[] ans = new int[n];
            for (int i = 0; i < n; i++) {
                ans[i] = (int) (Math.random() * v);
            }
            return ans;
        }

        // 为了测试
        // 对数器
        public static void main(String[] args) {
            int n = 15;
            int v = 30;
            int testTime = 20000;
            System.out.println("测试开始");
            for (int i = 0; i < testTime; i++) {
                int len = (int) (Math.random() * n) + 1;
                int[] nums = randomArray(len, v);
                int ans1 = maxSum1(nums);
                int ans2 = maxSum2(nums);
                if (ans1 != ans2) {
                    System.out.println("出错了!");
                }
            }
            System.out.println("测试结束");
        }

    }


}

