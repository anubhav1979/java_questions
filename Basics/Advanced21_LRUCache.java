import java.util.LinkedHashMap;
import java.util.Map;

public class Advanced21_LRUCache<K, V> extends LinkedHashMap<K, V> {
    private final int capacity;

    Advanced21_LRUCache(int capacity) {
        super(capacity + 1, 0.75f, true);
        if (capacity < 1) throw new IllegalArgumentException("Capacity must be positive");
        this.capacity = capacity;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > capacity;
    }

    public static void main(String[] args) {
        Advanced21_LRUCache<Integer, String> cache = new Advanced21_LRUCache<>(2);
        cache.put(1, "one");
        cache.put(2, "two");
        cache.get(1);
        cache.put(3, "three");
        System.out.println(cache);
    }
}