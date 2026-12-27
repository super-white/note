package class001;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.math.BigInteger;

/**
 * @Author: wlf
 * @Date: 2026/12/17 16:10
 * @Description:
 */
public class A07MathUtils {

    // 求最大公约数、最小公倍数
    public class GcdAndLcm {

        // 证明辗转相除法就是证明如下关系：
        // gcd(a, b) = gcd(b, a % b)
        // 假设a % b = r，即需要证明的关系为：gcd(a, b) = gcd(b, r)
        // 证明过程：
        // 因为a % b = r，所以如下两个等式必然成立
        // 1) a = b * q + r，q为0、1、2、3....中的一个整数
        // 2) r = a − b * q，q为0、1、2、3....中的一个整数
        // 假设u是a和b的公因子，则有: a = s * u, b = t * u
        // 把a和b带入2)得到，r = s * u - t * u * q = (s - t * q) * u
        // 这说明 : u如果是a和b的公因子，那么u也是r的因子
        // 假设v是b和r的公因子，则有: b = x * v, r = y * v
        // 把b和r带入1)得到，a = x * v * q + y * v = (x * q + y) * v
        // 这说明 : v如果是b和r的公因子，那么v也是a的公因子
        // 综上，a和b的每一个公因子 也是 b和r的一个公因子，反之亦然
        // 所以，a和b的全体公因子集合 = b和r的全体公因子集合
        // 即gcd(a, b) = gcd(b, r)
        // 证明结束
        // 最大公约数
        public static long gcd(long a, long b) {
            return b == 0 ? a : gcd(b, a % b);
        }
        // 最小公倍数
        public static long lcm(long a, long b) {
            return (long) a / gcd(a, b) * b;
        }
    }

    // 一个正整数如果能被 a 或 b 整除，那么它是神奇的。
    // 给定三个整数 n , a , b ，返回第 n 个神奇的数字。
    // 因为答案可能很大，所以返回答案 对 1000000007 取模
    public class NthMagicalNumber {
        public static int nthMagicalNumber(int n, int a, int b) {
            long lcm = lcm(a, b);
            long ans = 0;
            // l = 0
            // r = (long) n * Math.min(a, b)
            // l......r
            for (long l = 0, r = (long) n * Math.min(a, b), m = 0; l <= r;) {
                m = (l + r) / 2;
                // 1....m
                if (m / a + m / b - m / lcm >= n) {
                    ans = m;
                    r = m - 1;
                } else {
                    l = m + 1;
                }
            }
            return (int) (ans % 1000000007);
        }

        public static long gcd(long a, long b) {
            return b == 0 ? a : gcd(b, a % b);
        }

        public static long lcm(long a, long b) {
            return (long) a / gcd(a, b) * b;
        }

    }

    // 加法、减法、乘法的同余原理
    // 不包括除法，因为除法必须求逆元，后续课讲述
    public class SameMod {

        // 为了测试
        public static long random() {
            return (long) (Math.random() * Long.MAX_VALUE);
        }

        // 计算 ((a + b) * (c - d) + (a * c - b * d)) % mod 的非负结果
        public static int f1(long a, long b, long c, long d, int mod) {
            BigInteger o1 = new BigInteger(String.valueOf(a)); // a
            BigInteger o2 = new BigInteger(String.valueOf(b)); // b
            BigInteger o3 = new BigInteger(String.valueOf(c)); // c
            BigInteger o4 = new BigInteger(String.valueOf(d)); // d
            BigInteger o5 = o1.add(o2); // a + b
            BigInteger o6 = o3.subtract(o4); // c - d
            BigInteger o7 = o1.multiply(o3); // a * c
            BigInteger o8 = o2.multiply(o4); // b * d
            BigInteger o9 = o5.multiply(o6); // (a + b) * (c - d)
            BigInteger o10 = o7.subtract(o8); // (a * c - b * d)
            BigInteger o11 = o9.add(o10); // ((a + b) * (c - d) + (a * c - b * d))
            // ((a + b) * (c - d) + (a * c - b * d)) % mod
            BigInteger o12 = o11.mod(new BigInteger(String.valueOf(mod)));
            if (o12.signum() == -1) {
                // 如果是负数那么+mod返回
                return o12.add(new BigInteger(String.valueOf(mod))).intValue();
            } else {
                // 如果不是负数直接返回
                return o12.intValue();
            }
        }

        // 计算 ((a + b) * (c - d) + (a * c - b * d)) % mod 的非负结果
        public static int f2(long a, long b, long c, long d, int mod) {
            int o1 = (int) (a % mod); // a
            int o2 = (int) (b % mod); // b
            int o3 = (int) (c % mod); // c
            int o4 = (int) (d % mod); // d
            int o5 = (o1 + o2) % mod; // a + b
            int o6 = (o3 - o4 + mod) % mod; // c - d
            int o7 = (int) (((long) o1 * o3) % mod); // a * c
            int o8 = (int) (((long) o2 * o4) % mod); // b * d
            int o9 = (int) (((long) o5 * o6) % mod); // (a + b) * (c - d)
            int o10 = (o7 - o8 + mod) % mod; // (a * c - b * d)
            int ans = (o9 + o10) % mod; // ((a + b) * (c - d) + (a * c - b * d)) % mod
            return ans;
        }

        public static void main(String[] args) {
            System.out.println("测试开始");
            int testTime = 100000;
            int mod = 1000000007;
            for (int i = 0; i < testTime; i++) {
                long a = random();
                long b = random();
                long c = random();
                long d = random();
                if (f1(a, b, c, d, mod) != f2(a, b, c, d, mod)) {
                    System.out.println("出错了!");
                }
            }
            System.out.println("测试结束");

            System.out.println("===");
            long a = random();
            long b = random();
            long c = random();
            long d = random();
            System.out.println("a : " + a);
            System.out.println("b : " + b);
            System.out.println("c : " + c);
            System.out.println("d : " + d);
            System.out.println("===");
            System.out.println("f1 : " + f1(a, b, c, d, mod));
            System.out.println("f2 : " + f2(a, b, c, d, mod));
        }

    }

    // 买苹果使用最少袋子
    // 本题已经找到了在线测试，就是本节课Code01_AppleMinBags2文件
    // 有装下8个苹果的袋子、装下6个苹果的袋子，一定要保证买苹果时所有使用的袋子都装满
    // 对于无法装满所有袋子的方案不予考虑，给定n个苹果，返回至少要多少个袋子
    // 如果不存在每个袋子都装满的方案返回-1
    public class AppleMinBags1 {

        public static int bags1(int apple) {
            int ans = f(apple);
            return ans == Integer.MAX_VALUE ? -1 : ans;
        }

        // 当前还有rest个苹果，使用的每个袋子必须装满，返回至少几个袋子
        public static int f(int rest) {
            if (rest < 0) {
                return Integer.MAX_VALUE;
            }
            if (rest == 0) {
                return 0;
            }
            // 使用8规格的袋子，剩余的苹果还需要几个袋子，有可能返回无效解
            int p1 = f(rest - 8);
            // 使用6规格的袋子，剩余的苹果还需要几个袋子，有可能返回无效解
            int p2 = f(rest - 6);
            p1 += p1 != Integer.MAX_VALUE ? 1 : 0;
            p2 += p2 != Integer.MAX_VALUE ? 1 : 0;
            return Math.min(p1, p2);
        }

        public static int bags2(int apple) {
            if ((apple & 1) != 0) {
                return -1;
            }
            if (apple < 18) {
                if (apple == 0) {
                    return 0;
                }
                if (apple == 6 || apple == 8) {
                    return 1;
                }
                if (apple == 12 || apple == 14 || apple == 16) {
                    return 2;
                }
                return -1;
            }
            return (apple - 18) / 8 + 3;
        }

        public static void main(String[] args) {
            for (int apple = 0; apple < 100; apple++) {
                System.out.println(apple + " : " + bags1(apple));
            }
        }

    }
    public class Code01_AppleMinBags2 {

        // 最优解
        public static int bags2(int apple) {
            if ((apple & 1) != 0) {
                return -1;
            }
            if (apple < 18) {
                if (apple == 0) {
                    return 0;
                }
                if (apple == 6 || apple == 8) {
                    return 1;
                }
                if (apple == 12 || apple == 14 || apple == 16) {
                    return 2;
                }
                return -1;
            }
            return (apple - 18) / 8 + 3;
        }

        public static void main(String[] args) throws Exception {
            FastReader in = new FastReader(System.in);
            PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
            int n = in.nextInt();
            out.println(bags2(n));
            out.flush();
            out.close();
        }

        // 读写工具类
        static class FastReader {
            private final byte[] buffer = new byte[1 << 16];
            private int ptr = 0, len = 0;
            private final InputStream in;

            FastReader(InputStream in) {
                this.in = in;
            }

            private int readByte() throws IOException {
                if (ptr >= len) {
                    len = in.read(buffer);
                    ptr = 0;
                    if (len <= 0)
                        return -1;
                }
                return buffer[ptr++];
            }

            int nextInt() throws IOException {
                int c;
                do {
                    c = readByte();
                } while (c <= ' ' && c != -1);
                boolean neg = false;
                if (c == '-') {
                    neg = true;
                    c = readByte();
                }
                int val = 0;
                while (c > ' ' && c != -1) {
                    val = val * 10 + (c - '0');
                    c = readByte();
                }
                return neg ? -val : val;
            }
        }

    }

    // N皇后问题
    public class NQueens {

        // 用数组表示路径实现的N皇后问题，不推荐
        public static int totalNQueens1(int n) {
            if (n < 1) {
                return 0;
            }
            return f1(0, new int[n], n);
        }

        // i : 当前来到的行
        // path : 0...i-1行的皇后，都摆在了哪些列
        // n : 是几皇后问题
        // 返回 : 0...i-1行已经摆完了，i....n-1行可以去尝试的情况下还能找到几种有效的方法
        public static int f1(int i, int[] path, int n) {
            if (i == n) {
                return 1;
            }
            int ans = 0;
            // 0 1 2 3 .. n-1
            // i j
            for (int j = 0; j < n; j++) {
                if (check(path, i, j)) {
                    path[i] = j;
                    ans += f1(i + 1, path, n);
                }
            }
            return ans;
        }

        // 当前在i行、j列的位置，摆了一个皇后
        // 0...i-1行的皇后状况，path[0...i-1]
        // 返回会不会冲突，不会冲突，有效！true
        // 会冲突，无效，返回false
        public static boolean check(int[] path, int i, int j) {
            // 当前 i
            // 当列 j
            for (int k = 0; k < i; k++) {
                // 0...i-1
                // 之前行 : k
                // 之前列 : path[k]
                if (j == path[k] || Math.abs(i - k) == Math.abs(j - path[k])) {
                    return false;
                }
            }
            return true;
        }

        // 用位信息表示路径实现的N皇后问题，推荐
        public static int totalNQueens2(int n) {
            if (n < 1) {
                return 0;
            }
            // n = 5
            // 1 << 5 = 0...100000 - 1
            // limit  = 0...011111;
            // n = 7
            // limit  = 0...01111111;
            int limit = (1 << n) - 1;
            return f2(limit, 0, 0, 0);
        }

        // limit : 当前是几皇后问题
        // 之前皇后的列影响：col
        // 之前皇后的右上 -> 左下对角线影响：left
        // 之前皇后的左上 -> 右下对角线影响：right
        public static int f2(int limit, int col, int left, int right) {
            if (col == limit) {
                // 所有皇后放完了！
                return 1;
            }
            // 总限制
            int ban = col | left | right;
            // ~ban : 1可放皇后，0不能放
            int candidate = limit & (~ban);
            // 放置皇后的尝试！
            int place = 0;
            // 一共有多少有效的方法
            int ans = 0;
            while (candidate != 0) {
                // 提取出最右侧的1
                // 0 0 1 1 1 0
                // 5 4 3 2 1 0
                // place :
                // 0 0 0 0 1 0
                // candidate :
                // 0 0 1 1 0 0
                // 5 4 3 2 1 0
                // place :
                // 0 0 0 1 0 0
                // candidate :
                // 0 0 1 0 0 0
                // 5 4 3 2 1 0
                // place :
                // 0 0 1 0 0 0
                // candidate :
                // 0 0 0 0 0 0
                // 5 4 3 2 1 0
                place = candidate & (-candidate);
                candidate ^= place;
                ans += f2(limit, col | place, (left | place) >> 1, (right | place) << 1);
            }
            return ans;
        }

        public static void main(String[] args) {
            int n = 14;
            long start, end;
            System.out.println("测试开始");
            System.out.println("解决" + n + "皇后问题");
            start = System.currentTimeMillis();
            System.out.println("方法1答案 : " + totalNQueens1(n));
            end = System.currentTimeMillis();
            System.out.println("方法1运行时间 : " + (end - start) + " 毫秒");

            start = System.currentTimeMillis();
            System.out.println("方法2答案 : " + totalNQueens2(n));
            end = System.currentTimeMillis();
            System.out.println("方法2运行时间 : " + (end - start) + " 毫秒");
            System.out.println("测试结束");

            System.out.println("=======");
            System.out.println("只有位运算的版本，才能10秒内跑完16皇后问题的求解过程");
            start = System.currentTimeMillis();
            int ans = totalNQueens2(16);
            end = System.currentTimeMillis();
            System.out.println("16皇后问题的答案 : " + ans);
            System.out.println("运行时间 : " + (end - start) + " 毫秒");
        }

    }
}