public class Basic06_Palindrome {
    static boolean isPalindrome(String text) {
        String normalized = text.replaceAll("[^A-Za-z0-9]", "").toLowerCase();
        int left = 0;
        int right = normalized.length() - 1;
        while (left < right) {
            if (normalized.charAt(left++) != normalized.charAt(right--)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String text = "A man, a plan, a canal: Panama";
        System.out.println(isPalindrome(text));
    }
}