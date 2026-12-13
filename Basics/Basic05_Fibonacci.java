import java.util.Arrays;

public class Basic05_Fibonacci {
    static long[] fibonacci(int count) {
        if (count < 0) {
            throw new IllegalArgumentException("Count cannot be negative");
        }
        long[] sequence = new long[count];
        if (count > 0) sequence[0] = 0;
        if (count > 1) sequence[1] = 1;
        for (int index = 2; index < count; index++) {
            sequence[index] = sequence[index - 1] + sequence[index - 2];
        }
        return sequence;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(fibonacci(10)));
    }
}