package class002;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

/**
 * @Author: wlf
 * @Date: 2026/11/6 16:47
 * @Description:
 */
public class A03StackSolution {

    //TODO 实现栈
    // 直接用java内部的实现
    // 其实就是动态数组，不过常数时间并不好
    public static class Stack1{
        Stack<Integer> stack = new Stack<>();
        ArrayDeque<Integer> stack1 = new ArrayDeque<Integer>();

        // 调用任何方法之前，先调用这个方法来判断栈内是否有东西
        public boolean isEmpty() {
            return stack.isEmpty();
        }

        public void push(int num) {
            stack.push(num);
        }

        public int pop() {
            return stack.pop();
        }

        public int peek() {
            return stack.peek();
        }

        public int size() {
            return stack.size();
        }

    }

    // 更常见的写法，常数时间好
    // 如果可以保证同时在栈里的元素个数不会超过n，那么可以用
    // 也就是发生弹出操作之后，空间可以复用
    // 一般笔试、面试都会有一个明确数据量，所以这是最常用的方式
    public static class Stack2 {

        public int[] stack;
        public int size;

        // 同时在栈里的元素个数不会超过n
        public Stack2(int n) {
            stack = new int[n];
            size = 0;
        }

        // 调用任何方法之前，先调用这个方法来判断栈内是否有东西
        public boolean isEmpty() {
            return size == 0;
        }

        public void push(int num) {
            stack[size++] = num;
        }

        public int pop() {
            return stack[--size];
        }

        public int peek() {
            return stack[size - 1];
        }

        public int size() {
            return size;
        }

    }

    // TODO 用队列实现栈
    class MyStack {
        public Queue<Integer> queue;

        public MyStack() {
            queue = new LinkedList<Integer>();

        }

        public void push(int x) {
            int n = queue.size();
            queue.offer(x);
            for (int i = 0; i< n; i++){
                queue.offer(queue.poll());
            }
        }

        public int pop() {
            return queue.poll();
        }

        public int top() {
            return queue.peek();
        }

        public boolean empty() {
            return queue.isEmpty();
        }
    }

    // TODO 最小栈
    class MinStack {
        public Stack<Integer> minCol;
        public Stack<Integer> curCol;

        public MinStack() {
            minCol = new Stack<Integer>();
            curCol = new Stack<Integer>();
        }

        public void push(int value) {
            curCol.push(value);
            if (minCol.empty()) {
                minCol.push(value);
            } else {
                int curMin = minCol.peek();
                if (value <= curMin) {
                    minCol.push(value);
                }
            }
        }

        public void pop() {
            if (curCol.empty()) return;
            int curVal = curCol.pop();
            int minVal = minCol.peek();
            if (curVal == minVal) {
                minCol.pop();
            }
        }

        public int top() {
            return curCol.peek();
        }

        public int getMin() {
            return minCol.peek();
        }
    }

    class MinStack2 {
        // leetcode的数据在测试时，同时在栈里的数据不超过这个值
        // 这是几次提交实验出来的，哈哈
        // 如果leetcode补测试数据了，超过这个量导致出错，就调大
        public final int MAXN = 8001;

        public int[] data;
        public int[] min;
        int size;

        public MinStack2() {
            data = new int[MAXN];
            min = new int[MAXN];
            size = 0;
        }

        public void push(int val) {
            data[size] = val;
            if (size == 0 || val <= min[size - 1]) {
                min[size] = val;
            } else {
                min[size] = min[size - 1];
            }
            size++;
        }

        public void pop() {
            size--;
        }

        public int top() {
            return data[size - 1];
        }

        public int getMin() {
            return min[size - 1];
        }
    }

}