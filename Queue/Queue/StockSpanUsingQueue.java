import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class StockSpanUsingQueue {
    public static int[] calculateSpan(int[] prices) {
        int n = prices.length;
        int[] span = new int[n];
        Queue<Integer> queue = new LinkedList<>(); // Stores indices

        for (int i = 0; i < n; i++) {
            int size = queue.size();
            int validCount = 0;

            // Filter out indices whose prices are <= current price, keeping larger ones
            for (int j = 0; j < size; j++) {
                int idx = queue.poll();
                if (prices[idx] > prices[i]) {
                    queue.offer(idx);
                    validCount++;
                }
            }

            // The last element added to the queue is the nearest greater price to the left
            int prevGreaterIndex = -1;
            for (int j = 0; j < validCount; j++) {
                prevGreaterIndex = queue.poll();
                queue.offer(prevGreaterIndex);
            }

            span[i] = (prevGreaterIndex == -1) ? (i + 1) : (i - prevGreaterIndex);
            queue.offer(i);
        }
        return span;
    }

    public static void main(String[] args) {
        int[] prices = {100, 80, 60, 70, 60, 75, 85};
        int[] result = calculateSpan(prices);

        System.out.println("Prices: " + Arrays.toString(prices));
        System.out.println("Spans:  " + Arrays.toString(result));
    }
}