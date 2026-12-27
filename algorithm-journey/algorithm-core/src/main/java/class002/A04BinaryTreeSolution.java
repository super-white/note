package class002;

import java.util.*;

/**
 * @Author: wlf
 * @Date: 2026/11/9 9:59
 * @Description:
 */
public class A04BinaryTreeSolution {
    public static class TreeNode {
        public int val;
        public TreeNode left;
        public TreeNode right;

        public TreeNode(int val) {
            this.val = val;
        }
    }

    //TODO 先序：根左右 中序：左根右 后序：左右根
    // 先序-递归
    public static void preOrder(TreeNode head) {
        if (head == null) return;
        System.out.println(head.val);
        preOrder(head.left);
        preOrder(head.right);
    }
    //中序-递归
    public static void inOrder(TreeNode head){
        if (head == null) return;
        inOrder(head.left);
        System.out.println(head.val);
        inOrder(head.right);
    }
    //后序-递归
    public static void posOrder(TreeNode head) {
        if (head == null) return;
        posOrder(head.left);
        posOrder(head.right);
        System.out.println(head.val);
    }

    //先序-迭代
    public static void preOrderIteration(TreeNode head) {
        Stack<TreeNode> stack = new Stack<>();
        stack.push(head);
        while (!stack.isEmpty()){
            TreeNode cur = stack.pop();
            System.out.println(cur.val);
            if (cur.right != null) stack.push(cur.right);
            if (cur.left != null) stack.push(cur.left);
        }
    }
    //中序-迭代
    public static void inOrderInteration(TreeNode head) {
        Stack<TreeNode> stack = new Stack<>();
        while (!stack.isEmpty() || head != null) {
            if (head != null) {
                stack.push(head);
                head = head.left;
            } else {
                TreeNode cur = stack.pop();
                System.out.println(cur.val);
                head = cur.right;
            }
        }
    }
    //后续-迭代
    public static void posOrderInteration(TreeNode head) {
        if (head != null) {
            Stack<TreeNode> stack = new Stack<>();
            Stack<TreeNode> collect = new Stack<>();
            stack.push(head);
            while (!stack.isEmpty()) {
                head = stack.pop();
                collect.push(head);
                if (head.left != null) {
                    stack.push(head.left);
                }
                if (head.right != null) {
                    stack.push(head.right);
                }
            }
            while (!collect.isEmpty()) {
                System.out.print(collect.pop().val + " ");
            }
            System.out.println();
        }
    }

    // TODO 二叉树的层序遍历
    public static class LevelOrderTraversal {

        // 不提交这个类
        public static class TreeNode {
            public int val;
            public TreeNode left;
            public TreeNode right;
        }

        // 提交时把方法名改为levelOrder，此方法为普通bfs，此题不推荐
        public static List<List<Integer>> levelOrder1(TreeNode root) {
            List<List<Integer>> ans = new ArrayList<>();
            if (root != null) {
                Queue<TreeNode> queue = new LinkedList<>();
                HashMap<TreeNode, Integer> levels = new HashMap<>();
                queue.add(root);
                levels.put(root, 0);
                while (!queue.isEmpty()) {
                    TreeNode cur = queue.poll();
                    int level = levels.get(cur);
                    if (ans.size() == level) {
                        ans.add(new ArrayList<>());
                    }
                    ans.get(level).add(cur.val);
                    if (cur.left != null) {
                        queue.add(cur.left);
                        levels.put(cur.left, level + 1);
                    }
                    if (cur.right != null) {
                        queue.add(cur.right);
                        levels.put(cur.right, level + 1);
                    }
                }
            }
            return ans;
        }

        // 如果测试数据量变大了就修改这个值
        public static int MAXN = 2001;

        public static TreeNode[] queue = new TreeNode[MAXN];

        public static int l, r;

        // 提交时把方法名改为levelOrder，此方法为每次处理一层的优化bfs，此题推荐
        public static List<List<Integer>> levelOrder2(TreeNode root) {
            List<List<Integer>> ans = new ArrayList<>();
            if (root != null) {
                l = r = 0;
                queue[r++] = root;
                while (l < r) { // 队列里还有东西
                    int size = r - l;
                    ArrayList<Integer> list = new ArrayList<Integer>();
                    for (int i = 0; i < size; i++) {
                        TreeNode cur = queue[l++];
                        list.add(cur.val);
                        if (cur.left != null) {
                            queue[r++] = cur.left;
                        }
                        if (cur.right != null) {
                            queue[r++] = cur.right;
                        }
                    }
                    ans.add(list);
                }
            }
            return ans;
        }

    }

    class Solution {
        public int MAXN = 2001;
        public TreeNode[] queue = new TreeNode[MAXN];

        public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
            List<List<Integer>> ans = new ArrayList<>();
            if (root == null) return ans;
            int l = 0,r = 0;
            queue[r++] = root;
            while(l < r) {
                int size = r - l;
                ArrayList<Integer> level = new ArrayList<>();
                boolean flag = false;
                if (ans.size() % 2 == 1){
                    flag = true;
                }
                for (int i = 0; i < size; i++) {
                    TreeNode cur = queue[l++];
                    level.add(cur.val);
                    if (cur.left != null) {
                        queue[r++] = cur.left;
                    }
                    if (cur.right != null){
                        queue[r++] = cur.right;
                    }
                }
                if (flag) {
                    int len = level.size();
                    List<Integer> list = new ArrayList<>();
                    while(size != 0) {
                        list.add(level.get(--size));
                    }
                    ans.add(list);
                } else {
                    ans.add(level);
                }


            }
            return ans;
        }
    }


    // 二叉树的最大特殊宽度
    public class WidthOfBinaryTree1 {

        // 不提交这个类
        public static class TreeNode {
            public int val;
            public TreeNode left;
            public TreeNode right;
        }

        // 提交以下的方法
        // 用每次处理一层的优化bfs就非常容易实现
        // 如果测试数据量变大了就修改这个值
        public static int MAXN = 3001;

        public static TreeNode[] nq = new TreeNode[MAXN];

        public static long[] iq = new long[MAXN];

        public static int l, r;

        public static int widthOfBinaryTree(TreeNode root) {
            int ans = 1;
            l = r = 0;
            nq[r] = root;
            iq[r++] = 1;
            while (l < r) {
                int size = r - l;
                ans = Math.max(ans, (int) (iq[r - 1] - iq[l] + 1));
                for (int i = 0; i < size; i++) {
                    TreeNode node = nq[l];
                    long id = iq[l++];
                    if (node.left != null) {
                        nq[r] = node.left;
                        iq[r++] = id * 2;
                    }
                    if (node.right != null) {
                        nq[r] = node.right;
                        iq[r++] = id * 2 + 1;
                    }
                }
            }
            return ans;
        }

    }

    // 求二叉树的最大、最小深度
    public class DepthOfBinaryTree {

        // 不提交这个类
        public static class TreeNode {
            public int val;
            public TreeNode left;
            public TreeNode right;
        }

        public static int maxDepth(TreeNode root) {
            return root == null ? 0 : Math.max(maxDepth(root.left), maxDepth(root.right)) + 1;
        }

        public int minDepth(TreeNode root) {
            if (root == null) {
                // 当前的树是空树
                return 0;
            }
            if (root.left == null && root.right == null) {
                // 当前root是叶节点
                return 1;
            }
            int ldeep = Integer.MAX_VALUE;
            int rdeep = Integer.MAX_VALUE;
            if (root.left != null) {
                ldeep = minDepth(root.left);
            }
            if (root.right != null) {
                rdeep = minDepth(root.right);
            }
            return Math.min(ldeep, rdeep) + 1;
        }

    }

    // 二叉树先序序列化和反序列化
    public class PreorderSerializeAndDeserialize {

        // 不提交这个类
        public static class TreeNode {
            public int val;
            public TreeNode left;
            public TreeNode right;

            public TreeNode(int v) {
                val = v;
            }
        }

        // 二叉树可以通过先序、后序或者按层遍历的方式序列化和反序列化
        // 但是，二叉树无法通过中序遍历的方式实现序列化和反序列化
        // 因为不同的两棵树，可能得到同样的中序序列，即便补了空位置也可能一样。
        // 比如如下两棵树
        //         __2
        //        /
        //       1
        //       和
        //       1__
        //          \
        //           2
        // 补足空位置的中序遍历结果都是{ null, 1, null, 2, null}
        // 提交这个类
        public class Codec {

            public String serialize(TreeNode root) {
                StringBuilder builder = new StringBuilder();
                f(root, builder);
                return builder.toString();
            }

            void f(TreeNode root, StringBuilder builder) {
                if (root == null) {
                    builder.append("#,");
                } else {
                    builder.append(root.val + ",");
                    f(root.left, builder);
                    f(root.right, builder);
                }
            }

            public TreeNode deserialize(String data) {
                String[] vals = data.split(",");
                cnt = 0;
                return g(vals);
            }

            // 当前数组消费到哪了
            public static int cnt;

            TreeNode g(String[] vals) {
                String cur = vals[cnt++];
                if (cur.equals("#")) {
                    return null;
                } else {
                    TreeNode head = new TreeNode(Integer.valueOf(cur));
                    head.left = g(vals);
                    head.right = g(vals);
                    return head;
                }
            }

        }

    }

    // TODO 二叉树按层序列化和反序列化
    public class Code06_LevelorderSerializeAndDeserialize {

        // 不提交这个类
        public static class TreeNode {
            public int val;
            public TreeNode left;
            public TreeNode right;

            public TreeNode(int v) {
                val = v;
            }
        }

        // 提交这个类
        // 按层序列化
        public class Codec {

            public static int MAXN = 10001;

            public static TreeNode[] queue = new TreeNode[MAXN];

            public static int l, r;

            public String serialize(TreeNode root) {
                StringBuilder builder = new StringBuilder();
                if (root != null) {
                    builder.append(root.val + ",");
                    l = 0;
                    r = 0;
                    queue[r++] = root;
                    while (l < r) {
                        root = queue[l++];
                        if (root.left != null) {
                            builder.append(root.left.val + ",");
                            queue[r++] = root.left;
                        } else {
                            builder.append("#,");
                        }
                        if (root.right != null) {
                            builder.append(root.right.val + ",");
                            queue[r++] = root.right;
                        } else {
                            builder.append("#,");
                        }
                    }
                }
                return builder.toString();
            }

            public TreeNode deserialize(String data) {
                if (data.equals("")) {
                    return null;
                }
                String[] nodes = data.split(",");
                int index = 0;
                TreeNode root = generate(nodes[index++]);
                l = 0;
                r = 0;
                queue[r++] = root;
                while (l < r) {
                    TreeNode cur = queue[l++];
                    cur.left = generate(nodes[index++]);
                    cur.right = generate(nodes[index++]);
                    if (cur.left != null) {
                        queue[r++] = cur.left;
                    }
                    if (cur.right != null) {
                        queue[r++] = cur.right;
                    }
                }
                return root;
            }

            private TreeNode generate(String val) {
                return val.equals("#") ? null : new TreeNode(Integer.valueOf(val));
            }

        }

    }

    // TODO 利用先序与中序遍历序列构造二叉树
    public class PreorderInorderBuildBinaryTree {

        // 不提交这个类
        public static class TreeNode {
            public int val;
            public TreeNode left;
            public TreeNode right;

            public TreeNode(int v) {
                val = v;
            }
        }

        // 提交如下的方法
        public static TreeNode buildTree(int[] pre, int[] in) {
            if (pre == null || in == null || pre.length != in.length) {
                return null;
            }
            HashMap<Integer, Integer> map = new HashMap<>();
            for (int i = 0; i < in.length; i++) {
                map.put(in[i], i);
            }
            return f(pre, 0, pre.length - 1, in, 0, in.length - 1, map);
        }

        public static TreeNode f(int[] pre, int l1, int r1, int[] in, int l2, int r2, HashMap<Integer, Integer> map) {
            if (l1 > r1) {
                return null;
            }
            TreeNode head = new TreeNode(pre[l1]);
            if (l1 == r1) {
                return head;
            }
            int k = map.get(pre[l1]);
            // pre : l1(........)[.......r1]
            // in  : (l2......)k[........r2]
            // (...)是左树对应，[...]是右树的对应
            head.left = f(pre, l1 + 1, l1 + k - l2, in, l2, k - 1, map);
            head.right = f(pre, l1 + k - l2 + 1, r1, in, k + 1, r2, map);
            return head;
        }

    }

    // 验证完全二叉树
    public class CompletenessOfBinaryTree {

        // 不提交这个类
        public static class TreeNode {
            public int val;
            public TreeNode left;
            public TreeNode right;
        }

        // 提交以下的方法
        // 如果测试数据量变大了就修改这个值
        public static int MAXN = 101;

        public static TreeNode[] queue = new TreeNode[MAXN];

        public static int l, r;

        public static boolean isCompleteTree(TreeNode h) {
            if (h == null) {
                return true;
            }
            l = r = 0;
            queue[r++] = h;
            // 是否遇到过左右两个孩子不双全的节点
            boolean leaf = false;
            while (l < r) {
                h = queue[l++];
                if ((h.left == null && h.right != null) || (leaf && (h.left != null || h.right != null))) {
                    return false;
                }
                if (h.left != null) {
                    queue[r++] = h.left;
                }
                if (h.right != null) {
                    queue[r++] = h.right;
                }
                if (h.left == null || h.right == null) {
                    leaf = true;
                }
            }
            return true;
        }

    }

    //TODO 求完全二叉树的节点个数
    public class CountCompleteTreeNodes {

        // 不提交这个类
        public static class TreeNode {
            public int val;
            public TreeNode left;
            public TreeNode right;
        }

        // 提交如下的方法
        public static int countNodes(TreeNode head) {
            if (head == null) {
                return 0;
            }
            return f(head, 1, mostLeft(head, 1));
        }

        // cur : 当前来到的节点
        // level :  当前来到的节点在第几层
        // h : 整棵树的高度，不是cur这棵子树的高度
        // 求 : cur这棵子树上有多少节点
        public static int f(TreeNode cur, int level, int h) {
            if (level == h) {
                return 1;
            }
            if (mostLeft(cur.right, level + 1) == h) {
                // cur右树上的最左节点，扎到了最深层
                return (1 << (h - level)) + f(cur.right, level + 1, h);
            } else {
                // cur右树上的最左节点，没扎到最深层
                return (1 << (h - level - 1)) + f(cur.left, level + 1, h);
            }
        }

        // 当前节点是cur，并且它在level层
        // 返回从cur开始不停往左，能扎到几层
        public static int mostLeft(TreeNode cur, int level) {
            while (cur != null) {
                level++;
                cur = cur.left;
            }
            return level - 1;
        }

    }

    // 普通二叉树上寻找两个节点的最近公共祖先
    public class LowestCommonAncestor {

        // 不提交这个类
        public static class TreeNode {
            public int val;
            public TreeNode left;
            public TreeNode right;
        }

        // 提交如下的方法
        public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
            if (root == null || root == p || root == q) {
                // 遇到空，或者p，或者q，直接返回
                return root;
            }
            TreeNode l = lowestCommonAncestor(root.left, p, q);
            TreeNode r = lowestCommonAncestor(root.right, p, q);
            if (l != null && r != null) {
                // 左树也搜到，右树也搜到，返回root
                return root;
            }
            if (l == null && r == null) {
                // 都没搜到返回空
                return null;
            }
            // l和r一个为空，一个不为空
            // 返回不空的那个
            return l != null ? l : r;
        }

    }

    // 搜索二叉树上寻找两个节点的最近公共祖先
    public class LowestCommonAncestorBinarySearch {

        // 不提交这个类
        public static class TreeNode {
            public int val;
            public TreeNode left;
            public TreeNode right;
        }

        // 提交如下的方法
        public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
            // root从上到下
            // 如果先遇到了p，说明p是答案
            // 如果先遇到了q，说明q是答案
            // 如果root在p~q的值之间，不用管p和q谁大谁小，只要root在中间，那么此时的root就是答案
            // 如果root在p~q的值的左侧，那么root往右移动
            // 如果root在p~q的值的右侧，那么root往左移动
            while (root.val != p.val && root.val != q.val) {
                if (Math.min(p.val, q.val) < root.val && root.val < Math.max(p.val, q.val)) {
                    break;
                }
                root = root.val < Math.min(p.val, q.val) ? root.right : root.left;
            }
            return root;
        }

    }

    // 收集累加和等于aim的所有路径
    public class PathSumII {

        // 不提交这个类
        public static class TreeNode {
            public int val;
            public TreeNode left;
            public TreeNode right;
        }

        // 提交如下的方法
        public static List<List<Integer>> pathSum(TreeNode root, int aim) {
            List<List<Integer>> ans = new ArrayList<>();
            if (root != null) {
                List<Integer> path = new ArrayList<>();
                f(root, aim, 0, path, ans);
            }
            return ans;
        }

        public static void f(TreeNode cur, int aim, int sum, List<Integer> path, List<List<Integer>> ans) {
            if (cur.left == null && cur.right == null) {
                // 叶节点
                if (cur.val + sum == aim) {
                    path.add(cur.val);
                    copy(path, ans);
                    path.remove(path.size() - 1);
                }
            } else {
                // 不是叶节点
                path.add(cur.val);
                if (cur.left != null) {
                    f(cur.left, aim, sum + cur.val, path, ans);
                }
                if (cur.right != null) {
                    f(cur.right, aim, sum + cur.val, path, ans);
                }
                path.remove(path.size() - 1);
            }
        }

        public static void copy(List<Integer> path, List<List<Integer>> ans) {
            List<Integer> copy = new ArrayList<>();
            for (Integer num : path) {
                copy.add(num);
            }
            ans.add(copy);
        }

    }

    // 验证平衡二叉树 任何节点左右子树高度相差不大于1
    public class BalancedBinaryTree {

        // 不提交这个类
        public static class TreeNode {
            public int val;
            public TreeNode left;
            public TreeNode right;
        }

        // 提交如下的方法
        public static boolean balance;

        public static boolean isBalanced(TreeNode root) {
            // balance是全局变量，所有调用过程共享
            // 所以每次判断开始时，设置为true
            balance = true;
            height(root);
            return balance;
        }

        // 一旦发现不平衡，返回什么高度已经不重要了
        public static int height(TreeNode cur) {
            if (!balance || cur == null) {
                return 0;
            }
            int lh = height(cur.left);
            int rh = height(cur.right);
            if (Math.abs(lh - rh) > 1) {
                balance = false;
            }
            return Math.max(lh, rh) + 1;
        }

    }

    // 验证搜索二叉树
    public class ValidateBinarySearchTree {

        // 不提交这个类
        public static class TreeNode {
            public int val;
            public TreeNode left;
            public TreeNode right;
        }

        // 提交以下的方法
        public static int MAXN = 10001;

        public static TreeNode[] stack = new TreeNode[MAXN];

        public static int r;

        // 提交时改名为isValidBST
        public static boolean isValidBST1(TreeNode head) {
            if (head == null) {
                return true;
            }
            TreeNode pre = null;
            r = 0;
            while (r > 0 || head != null) {
                if (head != null) {
                    stack[r++] = head;
                    head = head.left;
                } else {
                    head = stack[--r];
                    if (pre != null && pre.val >= head.val) {
                        return false;
                    }
                    pre = head;
                    head = head.right;
                }
            }
            return true;
        }

        public static long min, max;

        // 提交时改名为isValidBST
        public static boolean isValidBST2(TreeNode head) {
            if (head == null) {
                min = Long.MAX_VALUE;
                max = Long.MIN_VALUE;
                return true;
            }
            boolean lok = isValidBST2(head.left);
            long lmin = min;
            long lmax = max;
            boolean rok = isValidBST2(head.right);
            long rmin = min;
            long rmax = max;
            min = Math.min(Math.min(lmin, rmin), head.val);
            max = Math.max(Math.max(lmax, rmax), head.val);
            return lok && rok && lmax < head.val && head.val < rmin;
        }

    }

    // 修剪搜索二叉树
    public class TrimBinarySearchTree {

        // 不提交这个类
        public static class TreeNode {
            public int val;
            public TreeNode left;
            public TreeNode right;
        }

        // 提交以下的方法
        // [low, high]
        public static TreeNode trimBST(TreeNode cur, int low, int high) {
            if (cur == null) {
                return null;
            }
            if (cur.val < low) {
                return trimBST(cur.right, low, high);
            }
            if (cur.val > high) {
                return trimBST(cur.left, low, high);
            }
            // cur在范围中
            cur.left = trimBST(cur.left, low, high);
            cur.right = trimBST(cur.right, low, high);
            return cur;
        }

    }

    // TODO 动态规划 二叉树打家劫舍问题
    public class HouseRobberIII {

        // 不提交这个类
        public static class TreeNode {
            public int val;
            public TreeNode left;
            public TreeNode right;
        }

        // 提交如下的方法
        public static int rob(TreeNode root) {
            f(root);
            return Math.max(yes, no);
        }

        // 全局变量，完成了X子树的遍历，返回之后
        // yes变成，X子树在偷头节点的情况下，最大的收益
        public static int yes;

        // 全局变量，完成了X子树的遍历，返回之后
        // no变成，X子树在不偷头节点的情况下，最大的收益
        public static int no;

        public static void f(TreeNode root) {
            if (root == null) {
                yes = 0;
                no = 0;
            } else {
                int y = root.val;
                int n = 0;
                f(root.left);
                y += no;
                n += Math.max(yes, no);
                f(root.right);
                y += no;
                n += Math.max(yes, no);
                yes = y;
                no = n;
            }
        }

    }


}
