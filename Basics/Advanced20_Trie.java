import java.util.HashMap;
import java.util.Map;

public class Advanced20_Trie {
    private static class Node {
        Map<Character, Node> children = new HashMap<>();
        boolean isWord;
    }

    private final Node root = new Node();

    void insert(String word) {
        Node current = root;
        for (char character : word.toLowerCase().toCharArray()) {
            current = current.children.computeIfAbsent(character, key -> new Node());
        }
        current.isWord = true;
    }

    boolean contains(String word) {
        Node node = find(word);
        return node != null && node.isWord;
    }

    boolean hasPrefix(String prefix) {
        return find(prefix) != null;
    }

    private Node find(String text) {
        Node current = root;
        for (char character : text.toLowerCase().toCharArray()) {
            current = current.children.get(character);
            if (current == null) return null;
        }
        return current;
    }

    public static void main(String[] args) {
        Advanced20_Trie trie = new Advanced20_Trie();
        trie.insert("java");
        trie.insert("javascript");
        System.out.println("Has 'java': " + trie.contains("java"));
        System.out.println("Has prefix 'script': " + trie.hasPrefix("script"));
    }
}