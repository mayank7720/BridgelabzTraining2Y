import java.util.LinkedList;
import java.util.Queue;

public class CircularTourQueue {
    public static int findStartingPump(int[] petrol, int[] distance) {
        int n = petrol.length;
        Queue<Integer> queue = new LinkedList<>();
        int currentPetrol = 0;
        int totalSurplus = 0;

        for (int i = 0; i < n; i++) {
            int net = petrol[i] - distance[i];
            totalSurplus += net;
            currentPetrol += net;
            queue.offer(i);

            // Remove pumps from the front of the queue while petrol balance is negative
            while (currentPetrol < 0 && !queue.isEmpty()) {
                int removedIdx = queue.poll();
                currentPetrol -= (petrol[removedIdx] - distance[removedIdx]);
            }
        }

        // If total petrol >= total distance, the front of the queue is the valid start
        if (totalSurplus >= 0 && !queue.isEmpty()) {
            return queue.peek();
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] petrol = {4, 6, 7, 4};
        int[] distance = {6, 5, 3, 5};

        int start = findStartingPump(petrol, distance);
        System.out.println("Starting Petrol Pump Index: " + start); // Output: 1
    }
}