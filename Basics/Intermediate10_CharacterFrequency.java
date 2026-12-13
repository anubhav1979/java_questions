import java.util.Map;
import java.util.TreeMap;

public class Intermediate10_CharacterFrequency {
    static Map<Character, Integer> frequencies(String text) {
        Map<Character, Integer> counts = new TreeMap<>();
        for (char character : text.toLowerCase().toCharArray()) {
            if (!Character.isWhitespace(character)) {
                counts.merge(character, 1, Integer::sum);
            }
        }
        return counts;
    }

    public static void main(String[] args) {
        System.out.println(frequencies("Java is fun"));
    }
}