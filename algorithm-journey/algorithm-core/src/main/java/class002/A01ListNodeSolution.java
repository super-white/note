package class002;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

/**
 * @Author: wlf
 * @Date: 2026/11/6 10:41
 * @Description:
 */
public class A01ListNodeSolution {
    public static class ListNode {
        public int val;
        public ListNode next;

        public ListNode(int val) {
            this.val = val;
        }

        public ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    // TODO 单链表翻转
    // 标准最优迭代版
    public static ListNode reverseList(ListNode head) {
        ListNode pre = null;
        while (head != null) {
            ListNode next = head.next;
            head.next = pre;
            pre = head;
            head = next;
        }
        return pre;
    }

    // 递归版 不推荐
    public ListNode reverseList1(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        // newHead 是反转之后新链表的头（原链表最后一个节点）
        ListNode newHead = reverseList1(head.next);
        head.next.next = head;
        head.next = null;
        return newHead;
    }


    public static class DoubleListNode {
        public int val;
        public DoubleListNode pre;
        public DoubleListNode next;

        public DoubleListNode(int val) {
            this.val = val;
        }
    }

    //TODO 双向链表翻转
    public static DoubleListNode reverseDoubleListNode(DoubleListNode head) {
        DoubleListNode pre = null;
        while (head != null) {
            DoubleListNode next = head.next;
            head.pre = next;
            head.next = pre;
            pre = head;
            head = next;
        }
        return pre;
    }

    // TODO 合并两个有序链表
    // 合并两个有序链表 将两个升序链表合并为一个新的 升序 链表并返回。新链表是通过拼接给定的两个链表的所有节点组成的。
    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode ans = null;
        ListNode point = null;
        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                if (ans == null) {
                    ans = new ListNode(list1.val);
                    point = ans;
                } else {
                    ListNode next = new ListNode(list1.val);
                    ans.next = next;
                    ans = next;
                }
                list1 = list1.next;
            } else {
                if (ans == null) {
                    ans = new ListNode(list2.val);
                    point = ans;
                } else {
                    ListNode next = new ListNode(list2.val);
                    ans.next = next;
                    ans = next;
                }
                list2 = list2.next;
            }
        }
        while (list1 != null) {
            if (ans == null) {
                ans = new ListNode(list1.val);
                point = ans;
            } else {
                ListNode next = new ListNode(list1.val);
                ans.next = next;
                ans = next;
            }
            list1 = list1.next;
        }
        while (list2 != null) {
            if (ans == null) {
                ans = new ListNode(list2.val);
                point = ans;
            } else {
                ListNode next = new ListNode(list2.val);
                ans.next = next;
                ans = next;
            }
            list2 = list2.next;
        }
        return point;
    }

    public static ListNode mergeTwoListsPlus(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0);
        ListNode cur = dummy;

        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                cur.next = list1;
                list1 = list1.next;
            } else {
                cur.next = list2;
                list2 = list2.next;
            }
            cur = cur.next;
        }

        cur.next = list1 != null ? list1 : list2;
        return dummy.next;
    }

    public static ListNode mergeTwoListsPlus1(ListNode head1, ListNode head2) {
        if (head1 == null || head2 == null) {
            return head1 == null ? head2 : head1;
        }
        ListNode head = head1.val <= head2.val ? head1 : head2;
        ListNode cur1 = head.next;
        ListNode cur2 = head == head1 ? head2 : head1;
        ListNode pre = head;
        while (cur1 != null && cur2 != null) {
            if (cur1.val <= cur2.val) {
                pre.next = cur1;
                cur1 = cur1.next;
            } else {
                pre.next = cur2;
                cur2 = cur2.next;
            }
            pre = pre.next;
        }
        pre.next = cur1 != null ? cur1 : cur2;
        return head;
    }

    // TODO 两数相加
    //给你两个 非空 的链表，表示两个非负的整数。它们每位数字都是按照 逆序 的方式存储的，并且每个节点只能存储 一位 数字。
    //请你将两个数相加，并以相同形式返回一个表示和的链表。
    //你可以假设除了数字 0 之外，这两个数都不会以 0 开头。
    public static ListNode mergetTwoLists(ListNode list1, ListNode list2) {
        if (list1 == null || list2 == null) return list1 == null ? list2 : list1;
        ListNode ans = new ListNode(-1);
        ListNode cur = ans;
        int carry = 0;
        while (list1 != null || list2 != null || carry != 0) {
            int val1 = 0;
            int val2 = 0;
            if (list1 != null) {
                val1 = list1.val;
                list1 = list1.next;
            }
            if (list2 != null) {
                val2 = list2.val;
                list2 = list2.next;
            }
            int val = (val1 + val2 + carry) % 10;
            carry = (val1 + val2 + carry) / 10;
            cur.next = new ListNode(val);
            cur = cur.next;
        }
        return ans.next;
    }

    // TODO 两数相加II
    //给你两个 非空 链表来代表两个非负整数。数字最高位位于链表开始位置。它们的每个节点只存储一位数字。将这两数相加会返回一个新的链表。
    //你可以假设除了数字 0 之外，这两个数字都不会以零开头。
    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode rL1 = reverseList(l1);
        ListNode rL2 = reverseList(l2);

        int carry = 0;
        ListNode rAns = new ListNode(-1);
        ListNode cur = rAns;
        while (rL1 != null || rL2 != null || carry != 0) {
            int val1 = 0;
            int val2 = 0;
            if (rL1 != null) {
                val1 = rL1.val;
                rL1 = rL1.next;
            }
            if (rL2 != null) {
                val2 = rL2.val;
                rL2 = rL2.next;
            }
            cur.next = new ListNode((val1 + val2 + carry) % 10);
            carry = (val1 + val2 + carry) / 10;
            cur = cur.next;
        }
        rAns = rAns.next;
        return reverseList(rAns);
    }

    // TODO partitionList  <X >=X
    public static ListNode partitionList(ListNode head, int x) {
        if (head == null) return head;
        ListNode leftHead = null, leftTail = null;   // <x区域
        ListNode rightHead = null, rightTail = null; // >= x 区域
        ListNode next = null;
        while (head != null) {
            next = head.next;
            head.next = null;
            int val = head.val;
            if (val < x) {
                if (leftHead == null) {
                    leftHead = head;
                } else {
                    leftTail.next = head;
                }
                leftTail = head;
            } else {
                if (rightHead == null) {
                    rightHead = head;
                } else {
                    rightTail.next = head;
                }
                rightTail = head;
            }
            head = next;
        }
        if (leftHead == null) {
            return rightHead;
        }
        leftTail.next = rightHead;
        return leftHead;

    }

    // TODO 合并k个连表 优先队列 有 K 个已经排好序的链表，把它们合并成 一个有序链表。
    /*
    链表1:  1 → 4 → 5
    链表2:  1 → 3 → 4
    链表3:  2 → 6

    合并后: 1 → 1 → 2 → 3 → 4 → 4 → 5 → 6
    */
    public static class MergeKSortedLists {

        // 不要提交这个类
        public static class ListNode {
            public int val;
            public ListNode next;
        }

        // 提交以下的方法
        public static ListNode mergeKLists(ArrayList<ListNode> arr) {
            // 小根堆
            PriorityQueue<ListNode> heap = new PriorityQueue<>((a, b) -> a.val - b.val);
            for (ListNode h : arr) {
                // 遍历所有的头！
                if (h != null) {
                    heap.add(h);
                }
            }
            if (heap.isEmpty()) {
                return null;
            }
            // 先弹出一个节点，做总头部
            ListNode h = heap.poll();
            ListNode pre = h;
            if (pre.next != null) {
                heap.add(pre.next);
            }
            while (!heap.isEmpty()) {
                ListNode cur = heap.poll();
                pre.next = cur;
                pre = cur;
                if (cur.next != null) {
                    heap.add(cur.next);
                }
            }
            return h;
        }

    }

    // TODO 返回两个无环链表相交的第一个节点
    public static ListNode getIntersectionNode(ListNode h1, ListNode h2) {
        if (h1 == null || h2 == null) {
            return null;
        }
        ListNode a = h1, b = h2;
        int diff = 0;
        while (a.next != null) {
            a = a.next;
            diff++;
        }
        while (b.next != null) {
            b = b.next;
            diff--;
        }
        if (a != b) {
            return null;
        }
        if (diff >= 0) {
            a = h1;
            b = h2;
        } else {
            a = h2;
            b = h1;
        }
        diff = Math.abs(diff);
        while (diff-- != 0) {
            a = a.next;
        }
        while (a != b) {
            a = a.next;
            b = b.next;
        }
        return a;
    }

    // TODO 二叉树的锯齿形层序遍历
    public class ZigzagLevelOrderTraversal {

        // 不提交这个类
        public static class TreeNode {
            public int val;
            public TreeNode left;
            public TreeNode right;
        }

        // 提交以下的方法
        // 用每次处理一层的优化bfs就非常容易实现
        // 如果测试数据量变大了就修改这个值
        public static int MAXN = 2001;

        public static TreeNode[] queue = new TreeNode[MAXN];

        public static int l, r;

        public static List<List<Integer>> zigzagLevelOrder(TreeNode root) {
            List<List<Integer>> ans = new ArrayList<>();
            if (root != null) {
                l = r = 0;
                queue[r++] = root;
                // false 代表从左往右
                // true 代表从右往左
                boolean reverse = false;
                while (l < r) {
                    int size = r - l;
                    ArrayList<Integer> list = new ArrayList<Integer>();
                    // reverse == false, 左 -> 右， l....r-1, 收集size个
                    // reverse == true,  右 -> 左， r-1....l, 收集size个
                    // 左 -> 右, i = i + 1
                    // 右 -> 左, i = i - 1
                    for (int i = reverse ? r - 1 : l, j = reverse ? -1 : 1, k = 0; k < size; i += j, k++) {
                        TreeNode cur = queue[i];
                        list.add(cur.val);
                    }
                    for (int i = 0; i < size; i++) {
                        TreeNode cur = queue[l++];
                        if (cur.left != null) {
                            queue[r++] = cur.left;
                        }
                        if (cur.right != null) {
                            queue[r++] = cur.right;
                        }
                    }
                    ans.add(list);
                    reverse = !reverse;
                }
            }
            return ans;
        }

    }

    // TODO 每k个节点一组翻转链表
    public class ReverseNodesInkGroup {

        // 不要提交这个类
        public static class ListNode {
            public int val;
            public ListNode next;
        }

        // 提交如下的方法
        public static ListNode reverseKGroup(ListNode head, int k) {
            ListNode start = head;
            ListNode end = teamEnd(start, k);
            if (end == null) {
                return head;
            }
            // 第一组很特殊因为牵扯到换头的问题
            head = end;
            reverse(start, end);
            // 翻转之后start变成了上一组的结尾节点
            ListNode lastTeamEnd = start;
            while (lastTeamEnd.next != null) {
                start = lastTeamEnd.next;
                end = teamEnd(start, k);
                if (end == null) {
                    return head;
                }
                reverse(start, end);
                lastTeamEnd.next = end;
                lastTeamEnd = start;
            }
            return head;
        }

        // 当前组的开始节点是s，往下数k个找到当前组的结束节点返回
        public static ListNode teamEnd(ListNode s, int k) {
            while (--k != 0 && s != null) {
                s = s.next;
            }
            return s;
        }

        // s -> a -> b -> c -> e -> 下一组的开始节点
        // 上面的链表通过如下的reverse方法调整成 : e -> c -> b -> a -> s -> 下一组的开始节点
        public static void reverse(ListNode s, ListNode e) {
            e = e.next;
            ListNode pre = null, cur = s, next = null;
            while (cur != e) {
                next = cur.next;
                cur.next = pre;
                pre = cur;
                cur = next;
            }
            s.next = e;
        }

    }

    // 复制带随机指针的链表
    public class CopyListWithRandomPointer {

        public static class Node {
            public int val;
            public Node next;
            public Node random;

            public Node(int v) {
                val = v;
            }
        }

        // 提交如下的方法
        public static Node copyRandomList(Node head) {
            if (head == null) {
                return null;
            }
            Node cur = head;
            Node next = null;
            // 1 -> 2 -> 3 -> ...
            // 变成 : 1 -> 1' -> 2 -> 2' -> 3 -> 3' -> ...
            while (cur != null) {
                next = cur.next;
                cur.next = new Node(cur.val);
                cur.next.next = next;
                cur = next;
            }
            cur = head;
            Node copy = null;
            // 利用上面新老节点的结构关系，设置每一个新节点的random指针
            while (cur != null) {
                next = cur.next.next;
                copy = cur.next;
                copy.random = cur.random != null ? cur.random.next : null;
                cur = next;
            }
            Node ans = head.next;
            cur = head;
            // 新老链表分离 : 老链表重新连在一起，新链表重新连在一起
            while (cur != null) {
                next = cur.next.next;
                copy = cur.next;
                cur.next = next;
                copy.next = next != null ? next.next : null;
                cur = next;
            }
            // 返回新链表的头节点
            return ans;
        }

    }


    // 判断链表是否是回文结构
    public class PalindromeLinkedList {

        // 不要提交这个类
        public static class ListNode {
            public int val;
            public ListNode next;
        }

        // 提交如下的方法
        public static boolean isPalindrome(ListNode head) {
            if (head == null || head.next == null) {
                return true;
            }
            ListNode slow = head, fast = head;
            // 找中点
            while (fast.next != null && fast.next.next != null) {
                slow = slow.next;
                fast = fast.next.next;
            }
            // 现在中点就是slow，从中点开始往后的节点逆序
            ListNode pre = slow;
            ListNode cur = pre.next;
            ListNode next = null;
            pre.next = null;
            while (cur != null) {
                next = cur.next;
                cur.next = pre;
                pre = cur;
                cur = next;
            }
            // 上面的过程已经把链表调整成从左右两侧往中间指
            // head -> ... -> slow <- ... <- pre
            boolean ans = true;
            ListNode left = head;
            ListNode right = pre;
            // left往右、right往左，每一步比对值是否一样，如果某一步不一样答案就是false
            while (left != null && right != null) {
                if (left.val != right.val) {
                    ans = false;
                    break;
                }
                left = left.next;
                right = right.next;
            }
            // 本着不坑的原则，把链表调整回原来的样子再返回判断结果
            cur = pre.next;
            pre.next = null;
            next = null;
            while (cur != null) {
                next = cur.next;
                cur.next = pre;
                pre = cur;
                cur = next;
            }
            return ans;
        }

    }

    //TODO 返回链表的第一个入环节点  经典的 Floyd 判圈算法（又称快慢指针算法 / 龟兔赛跑算法）来检测链表中的环
    public class LinkedListCycleII {

        // 不要提交这个类
        public static class ListNode {
            public int val;
            public ListNode next;
        }

        // 提交如下的方法
        public static ListNode detectCycle(ListNode head) {
            if (head == null || head.next == null || head.next.next == null) {
                return null;
            }
            ListNode slow = head.next;
            ListNode fast = head.next.next;
            while (slow != fast) {
                if (fast.next == null || fast.next.next == null) {
                    return null;
                }
                slow = slow.next;
                fast = fast.next.next;
            }
            fast = head;
            while (slow != fast) {
                slow = slow.next;
                fast = fast.next;
            }
            return slow;
        }

    }

    // TODO 排序链表
    // 要求时间复杂度O(n*logn)，额外空间复杂度O(1)，还要求稳定性
    // 数组排序做不到，链表排序可以
    public class SortList {

        // 不要提交这个类
        public static class ListNode {
            public int val;
            public ListNode next;
        }

        // 提交如下的方法
        // 时间复杂度O(n*logn)，额外空间复杂度O(1)，有稳定性
        // 注意为了额外空间复杂度O(1)，所以不能使用递归
        // 因为mergeSort递归需要O(log n)的额外空间
        public static ListNode sortList(ListNode head) {
            int n = 0;
            ListNode cur = head;
            while (cur != null) {
                n++;
                cur = cur.next;
            }
            // l1...r1 每组的左部分
            // l2...r2 每组的右部分
            // next 下一组的开头
            // lastTeamEnd 上一组的结尾
            ListNode l1, r1, l2, r2, next, lastTeamEnd;
            for (int step = 1; step < n; step <<= 1) {
                // 第一组很特殊，因为要决定整个链表的头，所以单独处理
                l1 = head;
                r1 = findEnd(l1, step);
                l2 = r1.next;
                r2 = findEnd(l2, step);
                next = r2.next;
                r1.next = null;
                r2.next = null;
                merge(l1, r1, l2, r2);
                head = start;
                lastTeamEnd = end;
                while (next != null) {
                    l1 = next;
                    r1 = findEnd(l1, step);
                    l2 = r1.next;
                    if (l2 == null) {
                        lastTeamEnd.next = l1;
                        break;
                    }
                    r2 = findEnd(l2, step);
                    next = r2.next;
                    r1.next = null;
                    r2.next = null;
                    merge(l1, r1, l2, r2);
                    lastTeamEnd.next = start;
                    lastTeamEnd = end;
                }
            }
            return head;
        }

        // 包括s在内，往下数k个节点返回
        // 如果不够，返回最后一个数到的非空节点
        public static ListNode findEnd(ListNode s, int k) {
            while (s.next != null && --k != 0) {
                s = s.next;
            }
            return s;
        }

        public static ListNode start;

        public static ListNode end;

        // l1...r1 -> null : 有序的左部分
        // l2...r2 -> null : 有序的右部分
        // 整体merge在一起，保证有序
        // 并且把全局变量start设置为整体的头，全局变量end设置为整体的尾
        public static void merge(ListNode l1, ListNode r1, ListNode l2, ListNode r2) {
            ListNode pre;
            if (l1.val <= l2.val) {
                start = l1;
                pre = l1;
                l1 = l1.next;
            } else {
                start = l2;
                pre = l2;
                l2 = l2.next;
            }
            while (l1 != null && l2 != null) {
                if (l1.val <= l2.val) {
                    pre.next = l1;
                    pre = l1;
                    l1 = l1.next;
                } else {
                    pre.next = l2;
                    pre = l2;
                    l2 = l2.next;
                }
            }
            if (l1 != null) {
                pre.next = l1;
                end = r1;
            } else {
                pre.next = l2;
                end = r2;
            }
        }

    }

}
