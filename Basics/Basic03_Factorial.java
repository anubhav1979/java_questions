public class Basic03_Factorial {
    static long factorial(int number) {
        if (number < 0 || number > 20) {
            throw new IllegalArgumentException("Number must be between 0 and 20");
        }

        long result = 1;
        for (int value = 2; value <= number; value++) {
            result *= value;
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println("5! = " + factorial(5));
    }
}