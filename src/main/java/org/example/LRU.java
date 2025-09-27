package org.example;

import java.util.HashMap;
import java.util.Map;

/**
 * LRU (Least Recently Used) Cache Implementation
 * 
 * This class implements a cache with LRU eviction policy using:
 * - HashMap for O(1) key lookup
 * - Doubly Linked List for O(1) insertion/deletion
 * 
 * Structure: head <-> [most recent] <-> ... <-> [least recent] <-> tail
 */
public class LRU {
    // HashMap to store key-node mappings for O(1) access
    private Map<String, Node> cache;
    
    // Dummy head node - points to most recently used item
    private Node head;
    
    // Dummy tail node - points to least recently used item  
    private Node tail;
    
    // Maximum capacity of the cache
    private int capacity;
    
    /**
     * Constructor initializes LRU cache with default capacity of 3
     * Creates dummy head and tail nodes to simplify edge cases
     */
    public LRU() {
        this.cache = new HashMap<>();
        this.head = new Node(); // Dummy head
        this.tail = new Node(); // Dummy tail
        this.capacity = 3;
        
        // Initialize empty doubly linked list: head <-> tail
        head.next = tail;
        tail.prev = head;
    }
    
    /**
     * Constructor with custom capacity
     * @param capacity Maximum number of items to store
     */
    public LRU(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.cache = new HashMap<>();
        this.head = new Node();
        this.tail = new Node(); 
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }

    /**
     * Removes a node from both the linked list and the cache
     * @param node The node to remove
     */
    private void removeFromCache(Node node) {
        if (node == null) return;
        
        // Remove from HashMap
        cache.remove(node.key);
        
        // Remove from doubly linked list
        Node previous = node.prev;
        Node next = node.next;
        previous.next = next;
        next.prev = previous;
        
        System.out.println("Removed from cache: " + node.key);
    }

    /**
     * Adds a new node right after head (most recently used position)
     * Also handles capacity overflow by removing LRU item
     * @param key The key to add
     * @param value The value to add
     */
    private void addToCache(String key, String value) {
        // Create new node
        Node newNode = new Node(key, value);
        
        // Add to HashMap
        cache.put(key, newNode);
        
        // Insert right after head (most recent position)
        Node nextNode = head.next;
        head.next = newNode;
        newNode.prev = head;
        newNode.next = nextNode;
        nextNode.prev = newNode;
        
        System.out.println("Added to cache: " + key + " = " + value);
        
        // Check for capacity overflow and remove LRU item if needed
        if (cache.size() > capacity) {
            Node lruNode = tail.prev; // Get least recently used node
            System.out.println("Cache overflow! Removing LRU item: " + lruNode.key);
            removeFromCache(lruNode);
        }
    }

    /**
     * Stores or updates a key-value pair in the cache
     * If key exists, updates its value and moves to front
     * If key doesn't exist, adds new entry (may evict LRU if at capacity)
     * 
     * @param key The key to store (cannot be null)
     * @param value The value to store (cannot be null)
     */
    public void put(String key, String value) {
        // Input validation
        if (key == null || value == null) {
            throw new IllegalArgumentException("Key and value cannot be null");
        }
        
        // If key already exists, remove old entry first
        if (cache.containsKey(key)) {
            System.out.println("Key '" + key + "' already exists, updating...");
            removeFromCache(cache.get(key));
        }
        
        // Add new entry (this will place it at the front as most recent)
        addToCache(key, value);
    }

    /**
     * Retrieves value for given key and marks it as most recently used
     * 
     * @param key The key to look up
     * @return The value associated with key, or null if key not found
     */
    public String get(String key) {
        // Input validation
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }
        
        // Check if key exists in cache
        if (cache.containsKey(key)) {
            Node node = cache.get(key);
            String value = node.value;
            
            System.out.println("Cache HIT for key: " + key);
            
            // Move to front (mark as most recently used)
            // Remove from current position
            removeFromCache(node);
            // Add back to front
            addToCache(key, value);
            
            return value;
        }
        
        System.out.println("Cache MISS for key: " + key);
        return null; // Key not found
    }
    
    /**
     * Returns current size of cache
     * @return Number of items in cache
     */
    public int size() {
        return cache.size();
    }
    
    /**
     * Displays current state of cache from most recent to least recent
     */
    public void displayCache() {
        System.out.print("Cache state (MRU -> LRU): ");
        Node current = head.next;
        while (current != tail) {
            System.out.print("[" + current.key + ":" + current.value + "] ");
            current = current.next;
        }
        System.out.println("(Size: " + cache.size() + "/" + capacity + ")");
    }
}
