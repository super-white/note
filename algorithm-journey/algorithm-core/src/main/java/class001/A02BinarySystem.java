package class001;

import java.util.HashSet;

/**
 * @Author: wlf
 * @Date: 2026/11/6 8:43
 * @Description:
 */
public class A02BinarySystem {
    /*
    * 运算符	名称	            左边空出的高位填什么
        >>	算术右移（有符号）	用符号位填充（即复制原来的最高位）
        >>>	逻辑右移（无符号）	永远填 0
    顺带一提：左移只有 << 一种。因为空出的是右边的低位，永远补 0，不涉及符号位，所以没有 <<< 这种东西。
    *
    * */


    //对于long类型完全同理
    // 不过要注意，如果是long类型的数字num，有64位
    public static void printBinary(int num) {
        for (int i = 31; i >= 0; i--) {
            System.out.print((num & (1 << i)) == 0 ? "0" : "1");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // 都一样适用
        int a = 78, b = -6, c = 0b1001110, d = 0x4e;  //正数 负数 二进制 十六进制
        printBinary(Integer.MAX_VALUE);
        printBinary(-Integer.MAX_VALUE);
        System.out.println(-Integer.MAX_VALUE);
        printBinary(-1);
        printBinary(~Integer.MAX_VALUE);
        printBinary(Integer.MIN_VALUE);
        printBinary(a);
        printBinary(~a); // 取反
        int e = ~a + 1;
        System.out.println(e);
        printBinary(e);
        // int、long的最小值，取相反数、绝对值，都是自己
        int f = Integer.MIN_VALUE;
        System.out.println(f);
        printBinary(f);
        System.out.println(-f);
        printBinary(-f);
        System.out.println(~f + 1);
        printBinary(~f + 1);
        System.out.println("===f===");
        // | & ^
        int g = 0b0001010;
        int h = 0b0001100;
        printBinary(g | h);
        printBinary(g & h);
        printBinary(g ^ h);
        System.out.println("===g、h===");
        // 可以这么写 : int num = 3231 | 6434;
        // 可以这么写 : int num = 3231 & 6434;
        // 不能这么写 : int num = 3231 || 6434;
        // 不能这么写 : int num = 3231 && 6434;
        // 因为 ||、&& 是 逻辑或、逻辑与，只能连接boolean类型
        // 不仅如此，|、& 连接的两侧一定都会计算
        // 而 ||、&& 有穿透性的特点
        System.out.println("test1测试开始");
        boolean test1 = returnTrue() | returnFalse();
        System.out.println("test1结果，" + test1);
        System.out.println("test2测试开始");
        boolean test2 = returnTrue() || returnFalse();
        System.out.println("test2结果，" + test2);
        System.out.println("test3测试开始");
        boolean test3 = returnFalse() & returnTrue();
        System.out.println("test3结果，" + test3);
        System.out.println("test4测试开始");
        boolean test4 = returnFalse() && returnTrue();
        System.out.println("test4结果，" + test4);
        System.out.println("===|、&、||、&&===");
        // <<
        int i = 0b0011010;
        printBinary(i);
        printBinary(i << 1);
        printBinary(i << 2);
        printBinary(i << 3);
        System.out.println("===i << ===");
        // 非负数 >> >>>，效果一样
        printBinary(i);
        printBinary(i >> 2);
        printBinary(i >>> 2);
        System.out.println("===i >> >>>===");
        // 负数 >> >>>，效果不一样
        int j = 0b11110000000000000000000000000000;
        printBinary(j);
        printBinary(j >> 2);
        printBinary(j >>> 2);
        System.out.println("===j >> >>>===");
        // 非负数 << 1，等同于乘以2
        // 非负数 << 2，等同于乘以4
        // 非负数 << 3，等同于乘以8
        // 非负数 << i，等同于乘以2的i次方
        // ...
        // 非负数 >> 1，等同于除以2
        // 非负数 >> 2，等同于除以4
        // 非负数 >> 3，等同于除以8
        // 非负数 >> i，等同于除以2的i次方
        // 只有非负数符合这个特征，负数不要用
        int k = 10;
        System.out.println(k);
        System.out.println(k << 1);
        System.out.println(k << 2);
        System.out.println(k << 3);
        System.out.println(k >> 1);
        System.out.println(k >> 2);
        System.out.println(k >> 3);
        System.out.println("===k===");

    }

    public static boolean returnTrue() {
        System.out.println("进入了returnTrue函数");
        return true;
    }

    public static boolean returnFalse() {
        System.out.println("进入了returnFalse函数");
        return false;
    }

    // 用异或运算交换两数的值
    public static class SwapExclusiveOr {

        public static void main(String[] args) {
            int a = -2323;
            int b = 10;
            a = a ^ b;
            b = a ^ b;
            a = a ^ b;
            System.out.println(a);
            System.out.println(b);

            int[] arr = {3, 5};
            swap(arr, 0, 1);
            System.out.println(arr[0]);
            System.out.println(arr[1]);
            swap(arr, 0, 0);
            System.out.println(arr[0]);

            int c = 5;
            int d = 5;
            c = c ^ d;
            d = c ^ d;
            c = c ^ d;
            System.out.println(c);
            System.out.println(d);
        }

        // 当i!=j，没问题，会完成交换功能
        // 当i==j，会出错
        // 所以知道这种写法即可，并不推荐
        public static void swap(int[] arr, int i, int j) {
            arr[i] = arr[i] ^ arr[j];
            arr[j] = arr[i] ^ arr[j];
            arr[i] = arr[i] ^ arr[j];
        }

    }

    // 不用任何判断语句和比较操作，返回两个数的最大值
    public static class GetMaxWithoutJudge {

        // 必须保证n一定是0或者1
        // 0变1，1变0
        public static int flip(int n) {
            return n ^ 1;
        }

        // 非负数返回1
        // 负数返回0
        public static int sign(int n) {
            return flip(n >>> 31);
        }

        // 有溢出风险的实现
        public static int getMax1(int a, int b) {
            int c = a - b;
            // c非负，returnA -> 1
            // c非负，returnB -> 0
            // c负数，returnA -> 0
            // c负数，returnB -> 1
            int returnA = sign(c);
            int returnB = flip(returnA);
            return a * returnA + b * returnB;
        }

        // 没有任何问题的实现
        public static int getMax2(int a, int b) {
            // c可能是溢出的
            int c = a - b;
            // a的符号
            int sa = sign(a);
            // b的符号
            int sb = sign(b);
            // c的符号
            int sc = sign(c);
            // 判断A和B，符号是不是不一样，如果不一样diffAB=1，如果一样diffAB=0
            int diffAB = sa ^ sb;
            // 判断A和B，符号是不是一样，如果一样sameAB=1，如果不一样sameAB=0
            int sameAB = flip(diffAB);
            int returnA = diffAB * sa + sameAB * sc;
            int returnB = flip(returnA);
            return a * returnA + b * returnB;
        }

        public static void main(String[] args) {
            int a = Integer.MIN_VALUE;
            int b = Integer.MAX_VALUE;
            // getMax1方法会错误，因为溢出
            System.out.println(getMax1(a, b));
            // getMax2方法永远正确
            System.out.println(getMax2(a, b));
        }

    }

    //TODO 找到缺失的数字
    public class MissingNumber {
        public static int missingNumber(int[] nums) {
            int eorAll = 0, eorHas = 0;
            for (int i = 0; i < nums.length; i++) {
                eorAll ^= i;
                eorHas ^= nums[i];
            }
            eorAll ^= nums.length;
            return eorAll ^ eorHas;
        }
    }

    // TODO 数组中1种数出现了奇数次，其他的数都出现了偶数次
    // 返回出现了奇数次的数
    public class SingleNumber {
        public static int singleNumber(int[] nums) {
            int eor = 0;
            for (int num : nums) {
                eor ^= num;
            }
            return eor;
        }
    }

    /*
    * 提取最右侧 1：x & (-x)
    *核心原理：补码以 x = 10110 为例：
           x = 0 0 1 0 1 1 0    (原码)
          -x 的求法：取反 + 1
       取反  = 1 1 0 1 0 0 1
        +1  = 1 1 0 1 0 1 0    (-x)
        x & (-x)   = 0 0 0 0 0 1 0    → 只保留了最右边那个 1

     x = A  1  000...0
        ↑     ↑
      最右1  后面全0
    -x = A' 0 111...1  + 1
       = A' 1 000...0

    去除最右侧的1
    n & (n - 1)
    *
    * */

    //TODO 数组中有2种数出现了奇数次，其他的数都出现了偶数次
    // 返回这2种出现了奇数次的数
    public class DoubleNumber1 {
        public static int[] singleNumber(int[] nums) {
            int eor1 = 0;
            for (int num : nums) {
                // nums中有2种数a、b出现了奇数次，其他的数都出现了偶数次
                eor1 ^= num;
            }
            // eor1 : a ^ b
            // Brian Kernighan算法
            // 提取出二进制里最右侧的1
            int rightOne = eor1 & (-eor1);
            // int rightOne = eor1 & (~(eor1 - 1));
            // int rightOne = Integer.lowestOneBit(eor1);
            // Long.lowestOneBit(x)  long版
            int eor2 = 0;
            for (int num : nums) {
                if ((num & rightOne) == 0) {
                    eor2 ^= num;
                }
            }
            return new int[]{eor2, eor1 ^ eor2};
        }
    }

    //TODO 数组中只有1种数出现次数少于m次，其他数都出现了m次
    // 返回出现次数小于m次的那种数
    public class Code06_OneKindNumberLessMtimes {
        public static int singleNumber(int[] nums) {
            return find(nums, 3);
        }

        // 更通用的方法
        // 已知数组中只有1种数出现次数少于m次，其他数都出现了m次
        // 返回出现次数小于m次的那种数
        public static int find(int[] arr, int m) {
            // cnts[0] : 0位上有多少个1
            // cnts[i] : i位上有多少个1
            // cnts[31] : 31位上有多少个1
            int[] cnts = new int[32];
            for (int num : arr) {
                for (int i = 0; i < 32; i++) {
                    cnts[i] += (num >> i) & 1;
                }
            }
            int ans = 0;
            for (int i = 0; i < 32; i++) {
                if (cnts[i] % m != 0) {
                    ans |= 1 << i;
                }
            }
            return ans;
        }
    }

    // TODO Brian Kernighan算法
    // 提取出二进制里最右侧的1
    // 判断一个整数是不是2的幂
    public class PowerOfTwo {
        public static boolean isPowerOfTwo(int n) {
            return n > 0 && n == (n & -n);
        }
    }

    //TODO 判断一个整数是不是3的幂
    public class PowerOfThree {

        // 如果一个数字是3的某次幂，那么这个数一定只含有3这个质数因子
        // 1162261467是int型范围内，最大的3的幂，它是3的19次方
        // 这个1162261467只含有3这个质数因子，如果n也是只含有3这个质数因子，那么
        // 1162261467 % n == 0
        // 反之如果1162261467 % n != 0 说明n一定含有其他因子
        public static boolean isPowerOfThree(int n) {
            return n > 0 && 1162261467 % n == 0;
        }

        public boolean isPowerOfThreeII(int n) {
            if (n <= 0) return false;
            while (n % 3 == 0) {
                n = n / 3;
            }
            return n == 1;
        }
    }

    // 已知n是非负数
    // 返回大于等于n的最小的2某次方
    // 如果int范围内不存在这样的数，返回整数最小值
    public static class Near2power {

        public static final int near2power(int n) {
            if (n <= 0) {
                return 1;      // 0、负数统一返回 1（2^0）
            }
            n--;   // 先把 n 减 1。这样做有两个好处：一是让"本身就是 2 的幂"的数（如 32）也能正确返回自身而不会跳到下一档；
            // 二是减 1 后所有位都变成需要被"填平"的形式。
            // 用 >>>（无符号右移）配合 |=，每次让 1 的传播范围翻倍
            n |= n >>> 1;
            n |= n >>> 2;
            n |= n >>> 4;
            n |= n >>> 8;
            n |= n >>> 16;
            return n + 1;  // 全 1 + 1 = 进位成 2 的幂
        }

        public static void main(String[] args) {
            int number = 100;
            System.out.println(near2power(number));
        }

    }

    // 给你两个整数 left 和 right ，表示区间 [left, right]
    // 返回此区间内所有数字 & 的结果
    // 包含 left 、right 端点
    // 提取公共前缀
    public static class LeftToRightAnd {


        /*
        * 为什么抹掉 right 的低 1 能得到答案
          考虑区间 [left, right]。对于 right 的某一位，如果它不是与 left 共有的前缀位，那么在 left 到 right 的递增过程中，
          这一位一定会经历「从 0 变到 1 又回落到 0」的变化，也就是区间里必然存在某数这一位是 0。按位与只要有一个 0 结果就是 0。
          所以凡是「非公共前缀」的低位，最终 AND 结果必为 0。right -= lowbit 正是在自低位向高位逐个清掉这些不稳定位，
          直到 right 缩小到不再大于 left 为止——此时 right 剩下的就是公共前缀（低位已全 0）。
        * 循环退出条件 left < right
          每轮把 right 变小（清掉一个低位的 1）。当 right 不再大于 left 时停止，返回当前的 right。因为被清掉的都是该置 0 的位，
          而保留下来的高位一定 ≥ left 的对应前缀，正好等于公共前缀。
        * */
        public static int rangeBitwiseAnd(int left, int right) {
            while (left < right) {
                right -= right & -right;
            }
            return right;
        }

        // 方法：找公共前缀（左移到相同，再左移回来）
        public static int rangeBitwiseAndShift(int left, int right) {
            int shift = 0;
            while (left != right) {
                left >>>= 1;
                right >>>= 1;
                shift++;
            }
            return left << shift;
        }

    }

    // 逆序二进制的状态
    public static class Code05_ReverseBits {

        // 逆序二进制的状态
        // 是不是看着头皮发麻啊？代码看着很魔幻吧？别慌
        public static int reverseBits(int n) {
            n = ((n & 0xaaaaaaaa) >>> 1) | ((n & 0x55555555) << 1);
            n = ((n & 0xcccccccc) >>> 2) | ((n & 0x33333333) << 2);
            n = ((n & 0xf0f0f0f0) >>> 4) | ((n & 0x0f0f0f0f) << 4);
            n = ((n & 0xff00ff00) >>> 8) | ((n & 0x00ff00ff) << 8);
            n = (n >>> 16) | (n << 16);
            return n;
        }

        public int reverseBitsC(int n) {
            int[] bitArray = new int[32];
            // 取出原数每一位，bitArray[0] = 原最高位bit31
            for (int i = 0; i < 32; i++) {
                bitArray[i] = (n >>> (i)) & 1;
            }
            int ans = 0;
            for (int j = 0; j < 32; j++) {
                if (bitArray[j] == 1) {
                    ans |= (1 << (31 - j));
                }
            }
            return ans;
        }

    }

    // 返回n的二进制中有几个1
    // 两个整数之间的 汉明距离 指的是这两个数字对应二进制位不同的位置的数目。
    // 给你两个整数 x 和 y，计算并返回它们之间的汉明距离
    public static class CountOnesBinarySystem {

        public static int hammingDistance(int x, int y) {
            return cntOnes(x ^ y);
        }

        // 返回n的二进制中有几个1
        // 这个实现脑洞太大了
        public static int cntOnes(int n) {
            n = (n & 0x55555555) + ((n >>> 1) & 0x55555555);
            n = (n & 0x33333333) + ((n >>> 2) & 0x33333333);
            n = (n & 0x0f0f0f0f) + ((n >>> 4) & 0x0f0f0f0f);
            n = (n & 0x00ff00ff) + ((n >>> 8) & 0x00ff00ff);
            n = (n & 0x0000ffff) + ((n >>> 16) & 0x0000ffff);
            return n;
        }

        public int hammingDistanceC(int x, int y) {
            int count = 0;
            for (int i = 0; i < 32; i++) {
                int fx = (x >>> i) & 1;
                int fy = (y >>> i) & 1;
                if (fx != fy) count++;
            }
            return count;
        }

    }

    // TODO 不用任何算术运算，只用位运算实现加减乘除
    // 代码实现中你找不到任何一个算术运算符
    public class BitOperationAddMinusMultiplyDivide {

        // 只提交Solution类
        class Solution {

            public static int MIN = Integer.MIN_VALUE;

            public static int divide(int a, int b) {
                if (a == MIN && b == MIN) {
                    // a和b都是整数最小
                    return 1;
                }
                if (a != MIN && b != MIN) {
                    // a和b都不是整数最小，那么正常去除
                    return div(a, b);
                }
                if (b == MIN) {
                    // a不是整数最小，b是整数最小
                    return 0;
                }
                // a是整数最小，b是-1，返回整数最大，因为题目里明确这么说了
                if (b == neg(1)) {
                    return Integer.MAX_VALUE;
                }
                // a是整数最小，b不是整数最小，b也不是-1
                a = add(a, b > 0 ? b : neg(b));
                int ans = div(a, b);
                int offset = b > 0 ? neg(1) : 1;
                return add(ans, offset);
            }

            // 必须保证a和b都不是整数最小值，返回a除以b的结果
            public static int div(int a, int b) {
                int x = a < 0 ? neg(a) : a;
                int y = b < 0 ? neg(b) : b;
                int ans = 0;
                for (int i = 30; i >= 0; i = minus(i, 1)) {
                    if ((x >> i) >= y) {
                        ans |= (1 << i);
                        x = minus(x, y << i);
                    }
                }
                return a < 0 ^ b < 0 ? neg(ans) : ans;
            }

            public static int add(int a, int b) {
                int ans = a;
                while (b != 0) {
                    // ans : a和b无进位相加的结果
                    ans = a ^ b;
                    // b : a和b相加时的进位信息
                    b = (a & b) << 1;
                    a = ans;
                }
                return ans;
            }

            public static int minus(int a, int b) {
                return add(a, neg(b));
            }

            public static int neg(int n) {
                return add(~n, 1);
            }

        }

        // 如下的multiply方法，也叫龟速乘，后面的课程有大用处 快速幂用
        // 很多时候，题目要求计算a * b，然后 % mod的结果
        // 过程就是课上讲的，每一步取模即可，后续的课程还会见到
        public static long multiply(long a, long b, long mod) {
            a = (a % mod + mod) % mod;
            b = (b % mod + mod) % mod;
            long ans = 0;
            while (b != 0) {
                if ((b & 1) != 0) {
                    ans = (ans + a) % mod;
                }
                a = (a + a) % mod;
                b >>= 1;
            }
            return ans;
        }

    }


    //TODO 位图的实现
    // Bitset(int size)
    // void add(int num)
    // void remove(int num)
    // void reverse(int num)
    // boolean contains(int num)
    public class BitsetSample {

        // 位图的实现
        // 使用时num不要超过初始化的大小
        public static class Bitset {
            public int[] set;

            // n个数字 : 0~n-1
            public Bitset(int n) {
                // a/b如果结果想向上取整，可以写成 : (a+b-1)/b
                // 前提是a和b都是非负数
                set = new int[(n + 31) / 32];
            }

            public void add(int num) {
                set[num / 32] |= 1 << (num % 32);
            }

            public void remove(int num) {
                set[num / 32] &= ~(1 << (num % 32));
            }

            public void reverse(int num) {
                set[num / 32] ^= 1 << (num % 32);
            }

            public boolean contains(int num) {
                return ((set[num / 32] >> (num % 32)) & 1) == 1;
            }

        }

        // 对数器测试
        public static void main(String[] args) {
            int n = 1000;
            int testTimes = 10000;
            System.out.println("测试开始");
            // 实现的位图结构
            Bitset bitSet = new Bitset(n);
            // 直接用HashSet做对比测试
            HashSet<Integer> hashSet = new HashSet<>();
            System.out.println("调用阶段开始");
            for (int i = 0; i < testTimes; i++) {
                double decide = Math.random();
                // number -> 0 ~ n-1，等概率得到
                int number = (int) (Math.random() * n);
                if (decide < 0.333) {
                    bitSet.add(number);
                    hashSet.add(number);
                } else if (decide < 0.666) {
                    bitSet.remove(number);
                    hashSet.remove(number);
                } else {
                    bitSet.reverse(number);
                    if (hashSet.contains(number)) {
                        hashSet.remove(number);
                    } else {
                        hashSet.add(number);
                    }
                }
            }
            System.out.println("调用阶段结束");
            System.out.println("验证阶段开始");
            for (int i = 0; i < n; i++) {
                if (bitSet.contains(i) != hashSet.contains(i)) {
                    System.out.println("出错了!");
                }
            }
            System.out.println("验证阶段结束");
            System.out.println("测试结束");
        }

    }

    //TODO 位图的实现
    // Bitset是一种能以紧凑形式存储位的数据结构
    // Bitset(int n) : 初始化n个位，所有位都是0
    // void fix(int i) : 将下标i的位上的值更新为1
    // void unfix(int i) : 将下标i的位上的值更新为0
    // void flip() : 翻转所有位的值
    // boolean all() : 是否所有位都是1
    // boolean one() : 是否至少有一位是1
    // int count() : 返回所有位中1的数量
    // String toString() : 返回所有位的状态
    public class DesignBitsetTest {

        class Bitset {
            private int[] set;
            private final int size;
            private int zeros;
            private int ones;
            private boolean reverse;

            public Bitset(int n) {
                set = new int[(n + 31) / 32];
                size = n;
                zeros = n;
                ones = 0;
                reverse = false;
            }

            // 把i这个数字加入到位图
            public void fix(int i) {
                int index = i / 32;
                int bit = i % 32;
                if (!reverse) {
                    // 位图所有位的状态，维持原始含义
                    // 0 : 不存在
                    // 1 : 存在
                    if ((set[index] & (1 << bit)) == 0) {
                        zeros--;
                        ones++;
                        set[index] |= (1 << bit);
                    }
                } else {
                    // 位图所有位的状态，翻转了
                    // 0 : 存在
                    // 1 : 不存在
                    if ((set[index] & (1 << bit)) != 0) {
                        zeros--;
                        ones++;
                        set[index] ^= (1 << bit);
                    }
                }
            }

            // 把i这个数字从位图中移除
            public void unfix(int i) {
                int index = i / 32;
                int bit = i % 32;
                if (!reverse) {
                    if ((set[index] & (1 << bit)) != 0) {
                        ones--;
                        zeros++;
                        set[index] ^= (1 << bit);
                    }
                } else {
                    if ((set[index] & (1 << bit)) == 0) {
                        ones--;
                        zeros++;
                        set[index] |= (1 << bit);
                    }
                }
            }

            public void flip() {
                reverse = !reverse;
                int tmp = zeros;
                zeros = ones;
                ones = tmp;
            }

            public boolean all() {
                return ones == size;
            }

            public boolean one() {
                return ones > 0;
            }

            public int count() {
                return ones;
            }

            public String toString() {
                StringBuilder builder = new StringBuilder();
                for (int i = 0, k = 0, number, status; i < size; k++) {
                    number = set[k];
                    for (int j = 0; j < 32 && i < size; j++, i++) {
                        status = (number >> j) & 1;
                        status ^= reverse ? 1 : 0;
                        builder.append(status);
                    }
                }
                return builder.toString();
            }

        }

    }

    // 爱吃香蕉的珂珂
    // 珂珂喜欢吃香蕉。这里有 n 堆香蕉，第 i 堆中有 piles[i] 根香蕉
    // 警卫已经离开了，将在 h 小时后回来。
    // 珂珂可以决定她吃香蕉的速度 k （单位：根/小时)
    // 每个小时，她将会选择一堆香蕉，从中吃掉 k 根
    // 如果这堆香蕉少于 k 根，她将吃掉这堆的所有香蕉，然后这一小时内不会再吃更多的香蕉
    // 珂珂喜欢慢慢吃，但仍然想在警卫回来前吃掉所有的香蕉。
    // 返回她可以在 h 小时内吃掉所有香蕉的最小速度 k（k 为整数）
    public class KokoEatingBananas {

        // 时间复杂度O(n * log(max))，额外空间复杂度O(1)
        public static int minEatingSpeed(int[] piles, int h) {
            // 最小且达标的速度，范围[l,r]
            int l = 1;
            int r = 0;
            for (int pile : piles) {
                r = Math.max(r, pile);
            }
            // [l,r]不停二分
            int ans = 0;
            int m = 0;
            while (l <= r) {
                // m = (l + r) / 2
                m = l + ((r - l) >> 1);
                if (f(piles, m) <= h) {
                    // 达标！
                    // 记录答案，去左侧二分
                    ans = m;
                    // l....m....r
                    // l..m-1
                    r = m - 1;
                } else {
                    // 不达标
                    l = m + 1;
                }
            }
            return ans;
        }

        // 香蕉重量都在piles
        // 速度就定成speed
        // 返回吃完所有的香蕉，耗费的小时数量
        public static long f(int[] piles, int speed) {
            long ans = 0;
            for (int pile : piles) {
                // (a/b)结果向上取整，如果a和b都是非负数，可以写成(a+b-1)/b
                // "讲解032-位图"讲了这种写法，不会的同学可以去看看
                // 这里不再赘述
                ans += (pile + speed - 1) / speed;
            }
            return ans;
        }

    }
}
