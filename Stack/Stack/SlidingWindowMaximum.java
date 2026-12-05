import java.util.Arrays;
import java.util.Stack;

public class SlidingWindowMaximum {
    static class MaxStack {
        Stack<int[]> stack = new Stack<>();

        void push(int val) {
            int max = stack.isEmpty() ? val : Math.max(val, stack.peek()[1]);
            stack.push(new int[]{val, max});
        }

        int pop() {
            return stack.pop()[0];
        }

        int getMax() {
            return stack.isEmpty() ? Integer.MIN_VALUE : stack.peek()[1];
        }

        boolean isEmpty() {
            return stack.isEmpty();
        }
    }

    public static int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] result = new int[n - k + 1];
        MaxStack inStack = new MaxStack();
        MaxStack outStack = new MaxStack();

        for (int i = 0; i < n; i++) {
            inStack.push(nums[i]);

            if (i >= k - 1) {
                result[i - k + 1] = Math.max(inStack.getMax(), outStack.getMax());

                if (outStack.isEmpty()) {
                    while (!inStack.isEmpty()) {
                        outStack.push(inStack.pop());
                    }
                }
                outStack.pop();
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] nums = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;
        int[] result = maxSlidingWindow(nums, k);

        System.out.println("Array: " + Arrays.toString(nums));
        System.out.println("Window Max (k=" + k + "): " + Arrays.toString(result));
    }
}