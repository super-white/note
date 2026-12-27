package class001;

/**
 * @Author: wlf
 * @Date: 2026/11/6 9:53
 * @Description:
 */
public class A04BinarySearch {

    // 有序数组,找存在v的值
    public static boolean exist(int[] arr, int v) {
        if (arr == null || arr.length == 0) return false;
        int l = 0, r = arr.length - 1, m = 0;
        while (l <= r) {
            m = l + (r - l) / 2;
            if (arr[m] == v) {
                return true;
            } else if (v < arr[m]) {
                r = m - 1;
            } else {
                l = m + 1;
            }
        }
        return false;
    }

    // 有序数组中找>=v的最左位置
    public static int findLeft(int[] arr, int v) {
        int l = 0, r = arr.length - 1, m = 0;
        int ans = -1;
        while (l <= r) {
            m = l + ((r - l) >> 1);
            if (v <= arr[m]) {
                ans = m;
                r = m - 1;
            } else {
                l = m + 1;
            }
        }
        return ans;
    }

    // 有序数组中找<=num的最右位置
    public static int findRight(int[] arr, int num ) {
        int l = 0, r = arr.length - 1 , m = 0;
        int ans = -1;
        while (l <= r) {
            m = l + ((r - l) >> 1);
            if (arr[m] <= num) {
                ans = m;
                l = m + 1;
            } else {
                r = m - 1;
            }
        }
        return ans;
    }

    // 寻找峰值 峰值元素是指其值严格大于左右相邻值的元素。
    //给你一个整数数组 nums，找到峰值元素并返回其索引。数组可能包含多个峰值，在这种情况下，返回 任何一个峰值 所在位置即可。
    public int findPeakElement(int[] nums) {
        if (nums == null ) return -1;
        if (nums.length < 2) return 0;
        if (nums[0] > nums[1]) return 0;
        int l = 0, r = nums.length-1, m = 0;
        if (nums[r-1] < nums[r]) return r;
        while (l <= r) {
            m = l + ((r-l) >> 1);
            if (nums[m] <= nums[m-1]) {
                r = m;
            } else if (nums[m] <= nums[m + 1]) {
                l = m;
            } else {
                return m;
            }
        }

        return -1;
    }


}