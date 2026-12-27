package class03;

import java.util.Arrays;

/**
 * @Author: wang.linfei1 可大内
 * @Date: 2026/12/17 13:35
 * @Description:
 */
public class A06KadaneS {

    // TODO 还未完成，压缩数组跑 Kadane
    // 子矩阵最大累加和问题
    // 给定一个二维数组grid，找到其中子矩阵的最大累加和
    // 返回拥有最大累加和的子矩阵左上角和右下角坐标
    // 如果有多个子矩阵都有最大累加和，返回哪一个都可以
    public class MaximumSubmatrix {

        // 如果行和列的规模都是n，时间复杂度O(n^3)，最优解了
        public static int[] getMaxMatrix(int[][] grid) {
            int n = grid.length;
            int m = grid[0].length;
            int max = Integer.MIN_VALUE;
            int a = 0, b = 0, c = 0, d = 0;
            int[] nums = new int[m];
            for (int up = 0; up < n; up++) {
                Arrays.fill(nums, 0);
                for (int down = up; down < n; down++) {
                    // 如下代码就是题目1的附加问题 :
                    // 子数组中找到拥有最大累加和的子数组
                    for (int l = 0, r = 0, pre = Integer.MIN_VALUE; r < m; r++) {
                        nums[r] += grid[down][r];
                        if (pre >= 0) {
                            pre += nums[r];
                        } else {
                            pre = nums[r];
                            l = r;
                        }
                        if (pre > max) {
                            max = pre;
                            a = up;
                            b = l;
                            c = down;
                            d = r;
                        }
                    }
                }
            }
            return new int[] { a, b, c, d };
        }

    }

    // TODO 经典 属于动态规划
    // 乘积最大子数组
    // 给你一个整数数组 nums
    // 请你找出数组中乘积最大的非空连续子数组
    // 并返回该子数组所对应的乘积
    public class MaximumProductSubarray {

        // 这节课讲完之后，测试数据又增加了
        // 用int类型的变量会让中间结果溢出
        // 所以改成用double类型的变量
        // 思路是不变的
        public static int maxProduct(int[] nums) {
            double ans = nums[0], min = nums[0], max = nums[0], curmin, curmax;
            for (int i = 1; i < nums.length; i++) {
                curmin = Math.min(nums[i], Math.min(min * nums[i], max * nums[i]));
                curmax = Math.max(nums[i], Math.max(min * nums[i], max * nums[i]));
                min = curmin;
                max = curmax;
                ans = Math.max(ans, max);
            }
            return (int) ans;
        }

    }



}