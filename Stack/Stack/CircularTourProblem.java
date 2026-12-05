import java.util.Stack;

public class CircularTourProblem {
    public static int findStartingPump(int[] petrol, int[] distance) {
        int n = petrol.length;
        Stack<Integer> stack = new Stack<>();
        int currentPetrol = 0;
        int deficit = 0;

        for (int i = 0; i < n; i++) {
            currentPetrol += petrol[i] - distance[i];
            stack.push(i);

            if (currentPetrol < 0) {
                deficit += currentPetrol;
                currentPetrol = 0;
                stack.clear();
            }
        }

        if (currentPetrol + deficit >= 0 && !stack.isEmpty()) {
            return stack.firstElement();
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