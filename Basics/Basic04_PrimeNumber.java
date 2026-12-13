public class Basic04_PrimeNumber {
    static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }
        for (int divisor = 2; divisor <= number / divisor; divisor++) {
            if (number % divisor == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int number = 29;
        System.out.println(number + (isPrime(number) ? " is" : " is not") + " prime");
    }
}