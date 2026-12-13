import java.util.ArrayDeque;
import java.util.Deque;

public class Intermediate12_BalancedBrackets {
    static boolean isBalanced(String text) {
        Deque<Character> openings = new ArrayDeque<>();
        for (char character : text.toCharArray()) {
            if (character == '(' || character == '[' || character == '{') {
                openings.push(character);
            } else if (character == ')' || character == ']' || character == '}') {
                if (openings.isEmpty() || !matches(openings.pop(), character)) return false;
            }
        }
        return openings.isEmpty();
    }

    private static boolean matches(char opening, char closing) {
        return (opening == '(' && closing == ')')
                || (opening == '[' && closing == ']')
                || (opening == '{' && closing == '}');
    }

    public static void main(String[] args) {
        System.out.println(isBalanced("{a[(b + c)]}"));
    }
}