package org.example;

/**
 * Comprehensive test suite for LRU Cache implementation
 * Tests various scenarios including normal operations, edge cases, and capacity overflow
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== LRU Cache Test Suite ===\n");
        
        // Test 1: Basic Operations
        testBasicOperations();
        
        // Test 2: Capacity Overflow
        testCapacityOverflow();
        
        // Test 3: Update Existing Key
        testUpdateExistingKey();
        
        // Test 4: Access Pattern Testing
        testAccessPattern();
        
        // Test 5: Edge Cases
        testEdgeCases();
        
        // Test 6: Custom Capacity
        testCustomCapacity();
        
        System.out.println("\n=== All Tests Completed ===");
    }
    
    /**
     * Test 1: Basic put and get operations
     */
    private static void testBasicOperations() {
        System.out.println("--- Test 1: Basic Operations ---");
        LRU lru = new LRU();
        
        // Add some items
        lru.put("name", "John");
        lru.put("age", "25");
        lru.put("city", "NYC");
        lru.displayCache();
        
        // Retrieve items
        System.out.println("Get 'name': " + lru.get("name"));
        System.out.println("Get 'age': " + lru.get("age"));
        System.out.println("Get 'nonexistent': " + lru.get("nonexistent"));
        lru.displayCache();
        
        System.out.println();
    }
    
    /**
     * Test 2: Test capacity overflow and LRU eviction
     */
    private static void testCapacityOverflow() {
        System.out.println("--- Test 2: Capacity Overflow ---");
        LRU lru = new LRU();
        
        // Fill to capacity (3 items)
        lru.put("first", "1");
        lru.put("second", "2");  
        lru.put("third", "3");
        lru.displayCache();
        
        // Add 4th item - should evict "first" (LRU)
        System.out.println("Adding 4th item (should evict 'first'):");
        lru.put("fourth", "4");
        lru.displayCache();
        
        // Verify "first" was evicted
        System.out.println("Trying to get evicted 'first': " + lru.get("first"));
        System.out.println("Getting 'fourth': " + lru.get("fourth"));
        
        System.out.println();
    }
    
    /**
     * Test 3: Update existing key
     */
    private static void testUpdateExistingKey() {
        System.out.println("--- Test 3: Update Existing Key ---");
        LRU lru = new LRU();
        
        lru.put("user", "Alice");
        lru.put("role", "admin");
        lru.displayCache();
        
        // Update existing key
        System.out.println("Updating 'user' from 'Alice' to 'Bob':");
        lru.put("user", "Bob");
        lru.displayCache();
        
        System.out.println("Get updated 'user': " + lru.get("user"));
        
        System.out.println();
    }
    
    /**
     * Test 4: Access pattern affects LRU order
     */
    private static void testAccessPattern() {
        System.out.println("--- Test 4: Access Pattern Testing ---");
        LRU lru = new LRU();
        
        // Add items
        lru.put("A", "Apple");
        lru.put("B", "Banana");
        lru.put("C", "Cherry");
        lru.displayCache();
        
        // Access "A" to make it most recent
        System.out.println("Accessing 'A' to make it most recent:");
        lru.get("A");
        lru.displayCache();
        
        // Add new item - should evict "B" (now LRU)
        System.out.println("Adding 'D' (should evict 'B' which is now LRU):");
        lru.put("D", "Date");
        lru.displayCache();
        
        // Verify "B" was evicted, "A" is still there
        System.out.println("Get 'A': " + lru.get("A"));
        System.out.println("Get 'B': " + lru.get("B"));
        
        System.out.println();
    }
    
    /**
     * Test 5: Edge cases and error handling
     */
    private static void testEdgeCases() {
        System.out.println("--- Test 5: Edge Cases ---");
        LRU lru = new LRU();
        
        // Test empty cache
        System.out.println("Get from empty cache: " + lru.get("empty"));
        lru.displayCache();
        
        // Test single item
        lru.put("single", "item");
        lru.displayCache();
        System.out.println("Get single item: " + lru.get("single"));
        lru.displayCache();
        
        // Test null handling
        try {
            lru.put(null, "value");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error for null key: " + e.getMessage());
        }
        
        try {
            lru.put("key", null);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error for null value: " + e.getMessage());
        }
        
        try {
            lru.get(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error for null get: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    /**
     * Test 6: Custom capacity constructor
     */
    private static void testCustomCapacity() {
        System.out.println("--- Test 6: Custom Capacity ---");
        
        // Test with capacity of 2
        LRU lru = new LRU(2);
        
        lru.put("X", "1");
        lru.put("Y", "2");
        lru.displayCache();
        
        // Adding 3rd item should evict first
        lru.put("Z", "3");
        lru.displayCache();
        
        System.out.println("Get 'X' (should be evicted): " + lru.get("X"));
        System.out.println("Get 'Y': " + lru.get("Y"));
        System.out.println("Get 'Z': " + lru.get("Z"));
        
        // Test invalid capacity
        try {
            LRU invalidLru = new LRU(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error for invalid capacity: " + e.getMessage());
        }
        
        System.out.println();
    }
}