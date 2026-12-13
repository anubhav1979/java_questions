import java.util.Arrays;

public class Intermediate09_MergeSort {
    static void sort(int[] values) {
        if (values.length > 1) sort(values, 0, values.length - 1);
    }

    private static void sort(int[] values, int start, int end) {
        if (start >= end) return;
        int middle = start + (end - start) / 2;
        sort(values, start, middle);
        sort(values, middle + 1, end);
        merge(values, start, middle, end);
    }

    private static void merge(int[] values, int start, int middle, int end) {
        int[] merged = new int[end - start + 1];
        int left = start;
        int right = middle + 1;
        int index = 0;
        while (left <= middle && right <= end) {
            merged[index++] = values[left] <= values[right] ? values[left++] : values[right++];
        }
        while (left <= middle) merged[index++] = values[left++];
        while (right <= end) merged[index++] = values[right++];
        System.arraycopy(merged, 0, values, start, merged.length);
    }

    public static void main(String[] args) {
        int[] values = {8, 3, 5, 1, 9, 2};
        sort(values);
        System.out.println(Arrays.toString(values));
    }
}