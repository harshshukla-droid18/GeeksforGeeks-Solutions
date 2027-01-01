class LRUCache {

    private static int capacity;

    private static java.util.LinkedHashMap<Integer, Integer> cache;

    LRUCache(int cap) {
        capacity = cap;

        cache = new java.util.LinkedHashMap<Integer, Integer>(
            16, 0.75f, true
        );
    }

    public static int get(int key) {
        if (cache.containsKey(key)) {
            return cache.get(key);
        }

        return -1;
    }

    public static void put(int key, int value) {
        if (capacity <= 0) {
            return;
        }

        cache.put(key, value);

        if (cache.size() > capacity) {
            int leastUsedKey = cache.keySet().iterator().next();
            cache.remove(leastUsedKey);
        }
    }
}