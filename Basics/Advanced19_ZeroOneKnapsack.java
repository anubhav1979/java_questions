public class Advanced19_ZeroOneKnapsack {
    static int maximumValue(int[] weights, int[] values, int capacity) {
        if (weights.length != values.length || capacity < 0) {
            throw new IllegalArgumentException("Invalid input");
        }
        int[] best = new int[capacity + 1];
        for (int item = 0; item < weights.length; item++) {
            if (weights[item] < 0) throw new IllegalArgumentException("Weights cannot be negative");
            for (int remaining = capacity; remaining >= weights[item]; remaining--) {
                best[remaining] = Math.max(best[remaining], best[remaining - weights[item]] + values[item]);
            }
        }
        return best[capacity];
    }

    public static void main(String[] args) {
        int[] weights = {2, 3, 4, 5};
        int[] values = {3, 4, 5, 6};
        System.out.println("Maximum value: " + maximumValue(weights, values, 5));
    }
}