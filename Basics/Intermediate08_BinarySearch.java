public class Intermediate08_BinarySearch {
    static int binarySearch(int[] sortedValues, int target) {
        int low = 0;
        int high = sortedValues.length - 1;
        while (low <= high) {
            int middle = low + (high - low) / 2;
            if (sortedValues[middle] == target) return middle;
            if (sortedValues[middle] < target) low = middle + 1;
            else high = middle - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] sortedValues = {2, 5, 8, 12, 16, 23, 38};
        System.out.println("Index: " + binarySearch(sortedValues, 16));
    }
}