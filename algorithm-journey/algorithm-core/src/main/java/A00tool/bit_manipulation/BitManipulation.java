package A00tool.bit_manipulation;


/*
*
* 位大致可以分成 7 类：
1.奇偶判断
2.乘除 2 的幂
3.取最低位的 1（lowbit）
4.判断是否是 2 的幂
5.交换两个数
6.状态压缩 / BitMask
7.大量布尔状态的压缩存储
其中真正值得深入的是 3、6、7。
* */

/*
*
| 操作      | 代码                          | 作用        |
| ------- | --------------------------- | --------- |
| 判断奇偶    | `x & 1`                     | 判断最低位     |
| 左移      | `x << n`                    | 乘 `2^n`   |
| 右移      | `x >> n`                    | 除 `2^n`   |
| 无符号右移   | `x >>> n`                   | 高位补 0     |
| 取最低位 1  | `x & -x`                    | Lowbit    |
| 消掉最低位 1 | `x & (x - 1)`               | 非常经典      |
| 判断 2 的幂 | `x > 0 && (x & (x-1)) == 0` | 经典题       |
| 统计 1    | `Integer.bitCount(x)`       | 二进制 1 的数量 |
| 设置第 i 位 | `x | (1 << i)`             | 开         |
| 清除第 i 位 | `x & ~(1 << i)`             | 关         |
| 翻转第 i 位 | `x ^ (1 << i)`              | toggle    |
| 检查第 i 位 | `(x & (1 << i)) != 0`       | 判断        |
| 最高位 1   | `Integer.highestOneBit(x)`  | 获取        |
| 最低位 1   | `Integer.lowestOneBit(x)`   | 获取        |
* */

/*
* 二进制和位运算
1）二进制和位的概念
2）正数怎么用二进制表达
3）负数怎么用二进制表达
4）打印二进制；直接定义二进制、十六进制的变量
5）常见的位运算（|、&、^、~、<<、>>、>>>）
6）解释打印二进制的函数
7）注意|、&是位运算或、位运算与；||、&&是逻辑或、逻辑与，两者是有区别的
8）相反数
9）整数最小值的特殊性(取绝对值还是自己)
10）为什么这么设计二进制（为了加法的逻辑是一套逻辑，没有条件转移），那么为啥加法逻辑如此重要呢？
11）关于溢出（自己确保自己的调用所得到的结果不会溢出，一定是自己确保的，计算机不会给你做检查）
12）位运算玩法很多很多，特别是异或运算（后面的课会详细讲述）、如何用位运算实现加减乘除（后面的课会详细讲述）
 * */
public class BitManipulation {

    public static void main(String[] args) {
        basic();

    }

    /*
     * 基础：& | ^ ~ << >> >>>  运算
     * */
    public static void basic() {
        int a = 5; // 0101
        int b = 3; // 0011

        // & 按位与
        System.out.println(a & b);
        // | 按位或
        System.out.println(a | b);
        // ^ 异或
        // a ^ a = 0
        //a ^ 0 = a
        //a ^ b ^ b = a
        System.out.println(a ^ b);
        // ~ 取反  int是32位  这里要结合补码理解。
        System.out.println(~a);

    }

    // 技巧一：判断奇偶数
    public static void JudgeOddAndEven(int a) {
        // 普通写法：现代 JVM 对 % 2 这种简单操作本身就可能优化，所以不要为了“位运算更快”盲目改业务代码
        if (a % 2 == 0) {
            // 偶数
        }
        // 位运算：
        if ((a & 1) == 0) {
            // 偶数
        } else {
            // 奇数
        }
    }

    // 技巧二：乘 2 / 除 2
    public static void shiftOperation(int a) {
        System.out.println(a << 1);   //a * 2
        System.out.println(a >> 1);   //a / 2
    }

    // 技巧三：x & -x —— 非常经典的 Lowbit  获取最低位1
    // 树状数组
    //状态压缩
    //二进制枚举
    //子集问题
    //位图
    //算法题
    public static void lowBit(int a) {
        System.out.println(a & -a);
    }

    // 技巧四：判断一个数是不是 2 的幂
    public static boolean powerOfTwo(int a) {
        return a > 0 && (a & (a - 1) ) == 0;
    }

    // 技巧五：x & (x - 1) —— 消掉最低位的 1
    public static void countBits(int a) {
        int count = 0;

        while (a != 0) {
            a = a & (a - 1);
            count++;
        }
        System.out.println(count);

    }

    // 技巧六：不用临时变量交换两个数  不过实际 Java 工程里不要这么写。
    public static void swap(int a,int b) {
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;
        System.out.println(a);
        System.out.println(b);
    }

    // 真正厉害的：BitMask 状态压缩 假设你有 10 个状态：吃饭
    //睡觉
    //跑步
    //游泳
    //唱歌
    //打球
    //看书
    //编程
    //旅游
    //电影
    public static void bitMask(int i) {
        // 普通做法可能是：
        boolean[] states = new boolean[10];
        // 但是我们可以：
        //一个 int 存 32 个 boolean 状态。 int = 32 bit
        int mask = 0;
        //设置某个状态 设置第 i 位：
        mask |= (1 << i);
        // 判断某个状态是否存在
        if ((mask & (1 << i)) != 0) {
            // 第 i 个状态存在
        }
        // 删除某个状态
        mask &= ~(1 << i);
        // 切换某个状态 这个在权限、开关、状态管理里面都非常好用。
        mask ^= (1 << i);

    }




}
