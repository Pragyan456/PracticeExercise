package example.category3;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class SimpleCacheImp<K, V> {
    /*
    Design a simple cache mechanism with TTL (Time To Live) functionality.
     */
    
    private final Map<K, CacheEntry<V>> cache;
    private final long defaultTTL;
    private final ScheduledExecutorService scheduler;

    public SimpleCacheImp(long defaultTTL) {
        this.cache = new HashMap<>();
        this.defaultTTL = defaultTTL;
        this.scheduler = Executors.newScheduledThreadPool(1);
        
        // Schedule cleanup task to run every minute
        scheduler.scheduleAtFixedRate(this::cleanupExpiredEntries, 1, 1, TimeUnit.MINUTES);
    }

    public void put(K key, V value) {
        put(key, value, defaultTTL);
    }

    public void put(K key, V value, long ttl) {
        long expirationTime = System.currentTimeMillis() + ttl;
        cache.put(key, new CacheEntry<>(value, expirationTime));
    }

    public V get(K key) {
        CacheEntry<V> entry = cache.get(key);
        if (entry != null && !entry.isExpired()) {
            return entry.getValue();
        } else {
            cache.remove(key);
            return null;
        }
    }

    public void remove(K key) {
        cache.remove(key);
    }

    private void cleanupExpiredEntries() {
        cache.entrySet().removeIf(entry -> entry.getValue().isExpired());
    }

    private static class CacheEntry<V> {
        private final V value;
        private final long expirationTime;

        public CacheEntry(V value, long expirationTime) {
            this.value = value;
            this.expirationTime = expirationTime;
        }

        public V getValue() {
            return value;
        }

        public boolean isExpired() {
            return System.currentTimeMillis() > expirationTime;
        }
    }

    // Shutdown method to clean up resources
    public void shutdown() {
        scheduler.shutdown();
    }
}