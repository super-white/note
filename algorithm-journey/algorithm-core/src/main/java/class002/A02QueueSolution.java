package class002;

import java.util.*;

/**
 * @Author: wlf
 * @Date: 2026/11/6 15:38
 * @Description:
 */
public class A02QueueSolution {

    // TODO 实现队列
    // 直接用java内部的实现
    // 其实内部就是双向链表，常数操作慢
    public static class Queue1 {

        // java中的双向链表LinkedList
        // 单向链表就足够了
        public Queue<Integer> queue = new LinkedList<>();

        // 调用任何方法之前，先调用这个方法来判断队列内是否有东西
        public boolean isEmpty() {
            return queue.isEmpty();
        }

        // 向队列中加入num，加到尾巴
        public void offer(int num) {
            queue.offer(num);
        }

        // 从队列拿，从头拿
        public int poll() {
            return queue.poll();
        }

        // 返回队列头的元素但是不弹出
        public int peek() {
            return queue.peek();
        }

        // 返回目前队列里有几个数
        public int size() {
            return queue.size();
        }

    }

    // 更常见的写法，常数时间好
    // 如果可以确定加入操作的总次数不超过n，那么可以用
    public static class Queue2 {

        public int[] queue;
        public int l;
        public int r;

        // 加入操作的总次数上限是多少，一定要明确
        public Queue2(int n) {
            queue = new int[n];
            l = 0;
            r = 0;
        }

        // 调用任何方法之前，先调用这个方法来判断队列内是否有东西
        public boolean isEmpty() {
            return l == r;
        }

        public void offer(int num) {
            queue[r++] = num;
        }

        public int poll() {
            return queue[l++];
        }
        // ?
        // l...r-1 r
        // [l..r)
        public int head() {
            return queue[l];
        }

        public int tail() {
            return queue[r - 1];
        }

        public int size() {
            return r - l;
        }

    }

    // TODO 设计循环队列
    public static class MyCircularQueue {
        public int limit;
        public int capicity;
        public int head;
        public int tail;
        public int[] arr;


        public MyCircularQueue(int k) {
            this.capicity = 0;
            this.limit = k;
            this.arr = new int[k];
            this.head = 0;
            this.tail = 0;
        }

        public boolean enQueue(int value) {
            if (isFull()) return false;
            if (isEmpty()) {
                arr[head] = value;
            } else {
                tail = (tail == limit - 1) ? 0 : tail+1;
                arr[tail] = value;
            }
            capicity++;
            return true;
        }

        public boolean deQueue() {
            if (isEmpty()) return false;
            head = (head == limit - 1) ? 0 : head + 1;

            capicity--;
            if(capicity == 0) {
                tail = head;
            }
            return true;
        }

        public int Front() {
            if (isEmpty()) return -1;
            return arr[head];
        }

        public int Rear() {
            if (isEmpty()) return -1;
            return arr[tail];
        }

        public boolean isEmpty() {
            return capicity == 0;
        }

        public boolean isFull() {
            return limit == capicity;
        }
    }

    // TODO 两个栈实现队列
    class MyQueue {
        public Stack<Integer> in;
        public Stack<Integer> out;

        public MyQueue() {
            in = new Stack<>();
            out = new Stack();

        }

        public void inToOut(){
            if(out.isEmpty()){
                while (!in.isEmpty()) {
                    out.push(in.pop());
                }
            }
        }

        public void push(int x) {
            in.push(x);
            inToOut();

        }

        public int pop() {
            if (empty()) return -1;
            inToOut();
            return out.pop();
        }

        public int peek() {
            if (empty()) return -1;
            inToOut();
            return out.peek();

        }

        public boolean empty() {
            return in.isEmpty() && out.isEmpty();

        }
    }


    // TODO 设计双端循环队列
    // 其实内部就是双向链表
    // 常数操作慢，但是leetcode数据量太小了，所以看不出劣势
    class MyCircularDeque1 {

        public Deque<Integer> deque = new LinkedList<>();
        public int size;
        public int limit;

        public MyCircularDeque1(int k) {
            size = 0;
            limit = k;
        }

        public boolean insertFront(int value) {
            if (isFull()) {
                return false;
            } else {
                deque.offerFirst(value);
                size++;
                return true;
            }
        }

        public boolean insertLast(int value) {
            if (isFull()) {
                return false;
            } else {
                deque.offerLast(value);
                size++;
                return true;
            }
        }

        public boolean deleteFront() {
            if (isEmpty()) {
                return false;
            } else {
                size--;
                deque.pollFirst();
                return true;
            }
        }

        public boolean deleteLast() {
            if (isEmpty()) {
                return false;
            } else {
                size--;
                deque.pollLast();
                return true;
            }
        }

        public int getFront() {
            if (isEmpty()) {
                return -1;
            } else {
                return deque.peekFirst();
            }
        }

        public int getRear() {
            if (isEmpty()) {
                return -1;
            } else {
                return deque.peekLast();
            }
        }

        public boolean isEmpty() {
            return size == 0;
        }

        public boolean isFull() {
            return size == limit;
        }

    }

    // 自己用数组实现，常数操作快，但是leetcode数据量太小了，看不出优势
    class MyCircularDeque2 {

        public int[] deque;
        public int l, r, size, limit;

        public MyCircularDeque2(int k) {
            deque = new int[k];
            l = r = size = 0;
            limit = k;
        }

        public boolean insertFront(int value) {
            if (isFull()) {
                return false;
            } else {
                if (isEmpty()) {
                    l = r = 0;
                    deque[0] = value;
                } else {
                    l = l == 0 ? (limit - 1) : (l - 1);
                    deque[l] = value;
                }
                size++;
                return true;
            }
        }

        public boolean insertLast(int value) {
            if (isFull()) {
                return false;
            } else {
                if (isEmpty()) {
                    l = r = 0;
                    deque[0] = value;
                } else {
                    r = r == limit - 1 ? 0 : (r + 1);
                    deque[r] = value;
                }
                size++;
                return true;
            }
        }

        public boolean deleteFront() {
            if (isEmpty()) {
                return false;
            } else {
                l = (l == limit - 1) ? 0 : (l + 1);
                size--;
                return true;
            }
        }

        public boolean deleteLast() {
            if (isEmpty()) {
                return false;
            } else {
                r = r == 0 ? (limit - 1) : (r - 1);
                size--;
                return true;
            }
        }

        public int getFront() {
            if (isEmpty()) {
                return -1;
            } else {
                return deque[l];
            }
        }

        public int getRear() {
            if (isEmpty()) {
                return -1;
            } else {
                return deque[r];
            }
        }

        public boolean isEmpty() {
            return size == 0;
        }

        public boolean isFull() {
            return size == limit;
        }

    }




}