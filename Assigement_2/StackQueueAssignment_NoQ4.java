import java.util.*;

public class StackQueueAssignment_NoQ4 {

    // ------------------------------------------------------------
    // (1) Reverse a string using a stack
    // ------------------------------------------------------------
    public static String reverseStringUsingStack(String s) {
        if (s == null) return null;

        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) {
            stack.push(c);
        }

        StringBuilder out = new StringBuilder(s.length());
        while (!stack.isEmpty()) {
            out.append(stack.pop());
        }
        return out.toString();
    }

    // ------------------------------------------------------------
    // (2) Sort a stack using only another stack
    //     Result: ascending order with the smallest element on top.
    // ------------------------------------------------------------
    public static void sortStackUsingAnotherStack(Stack<Integer> stack) {
        if (stack == null) return;

        Stack<Integer> aux = new Stack<>();

        while (!stack.isEmpty()) {
            int temp = stack.pop();

            // Keep aux sorted (largest at top)
            while (!aux.isEmpty() && aux.peek() > temp) {
                stack.push(aux.pop());
            }
            aux.push(temp);
        }

        // Move back so that the smallest ends up on top of "stack"
        while (!aux.isEmpty()) {
            stack.push(aux.pop());
        }
    }

    // ------------------------------------------------------------
    // (3) Reverse order of elements in a queue
    // ------------------------------------------------------------
    public static <T> void reverseQueue(Queue<T> queue) {
        if (queue == null) return;

        Stack<T> stack = new Stack<>();
        while (!queue.isEmpty()) {
            stack.push(queue.remove());
        }
        while (!stack.isEmpty()) {
            queue.add(stack.pop());
        }
    }

    // ------------------------------------------------------------
    // (5) Merge two sorted queues into one sorted queue (ascending)
    //     Assumption: q1 and q2 are sorted ascending (front is smallest).
    // ------------------------------------------------------------
    public static Queue<Integer> mergeTwoSortedQueues(Queue<Integer> q1, Queue<Integer> q2) {
        if (q1 == null || q2 == null) {
            throw new IllegalArgumentException("Queues must not be null");
        }

        Queue<Integer> merged = new LinkedList<>();

        while (!q1.isEmpty() && !q2.isEmpty()) {
            if (q1.peek() <= q2.peek()) {
                merged.add(q1.remove());
            } else {
                merged.add(q2.remove());
            }
        }

        while (!q1.isEmpty()) merged.add(q1.remove());
        while (!q2.isEmpty()) merged.add(q2.remove());

        return merged;
    }

    // ------------------------------------------------------------
    // Demo / Testing
    // ------------------------------------------------------------
    public static void main(String[] args) {

        // 1) Reverse string
        String s = "DataStructures";
        System.out.println("1) Reverse String Using Stack");
        System.out.println("Original: " + s);
        System.out.println("Reversed: " + reverseStringUsingStack(s));
        System.out.println("--------------------------------------------------");

        // 2) Sort stack using another stack
        Stack<Integer> st = new Stack<>();
        st.push(3);
        st.push(1);
        st.push(4);
        st.push(2);
        st.push(5);

        System.out.println("2) Sort Stack Using Another Stack");
        System.out.println("Before: " + st);
        sortStackUsingAnotherStack(st);
        System.out.println("After : " + st + "  (Top is smallest)");
        System.out.println("--------------------------------------------------");

        // 3) Reverse queue
        Queue<Integer> q = new LinkedList<>(Arrays.asList(10, 20, 30, 40));
        System.out.println("3) Reverse Queue");
        System.out.println("Before: " + q);
        reverseQueue(q);
        System.out.println("After : " + q);
        System.out.println("--------------------------------------------------");

        // 5) Merge two sorted queues
        Queue<Integer> q1 = new LinkedList<>(Arrays.asList(1, 3, 5, 7));
        Queue<Integer> q2 = new LinkedList<>(Arrays.asList(2, 4, 6, 8));
        System.out.println("5) Merge Two Sorted Queues");
        System.out.println("q1: " + q1);
        System.out.println("q2: " + q2);
        Queue<Integer> merged = mergeTwoSortedQueues(q1, q2);
        System.out.println("Merged: " + merged);
    }
}
