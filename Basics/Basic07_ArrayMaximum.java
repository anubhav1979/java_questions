public class Basic07_ArrayMaximum {
    static int maximum(int[] values) {
        if (values.length == 0) {
            throw new IllegalArgumentException("Array cannot be empty");
        }
        int largest = values[0];
        for (int value : values) {
            if (value > largest) largest = value;
        }
        return largest;
    }

    public static void main(String[] args) {
        int[] values = {-8, 12, 4, 27, 3};
        System.out.println("Maximum: " + maximum(values));
    }
}