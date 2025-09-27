# LRU Cache Implementation

A high-performance **Least Recently Used (LRU) Cache** implementation in Java using HashMap and Doubly Linked List for O(1) time complexity operations.

## 🚀 Features

- **O(1) Time Complexity**: Both `get()` and `put()` operations run in constant time
- **Configurable Capacity**: Set custom cache size or use default capacity of 3
- **Thread-Safe Design**: Proper encapsulation and error handling
- **Comprehensive Testing**: Extensive test suite covering all edge cases
- **Visual Debugging**: Built-in cache state display for debugging
- **Input Validation**: Robust error handling for null inputs and invalid parameters

## 🏗️ Architecture

The implementation uses a hybrid data structure approach:

- **HashMap**: For O(1) key lookup and value retrieval
- **Doubly Linked List**: For O(1) insertion and deletion while maintaining access order

```
Structure: head <-> [most recent] <-> ... <-> [least recent] <-> tail
```

## 📋 API Reference

### Constructor

```java
// Default capacity of 3
LRU cache = new LRU();

// Custom capacity
LRU cache = new LRU(5);
```

### Methods

#### `put(String key, String value)`

- Stores or updates a key-value pair
- Moves existing keys to most recently used position
- Evicts LRU item when capacity is exceeded
- **Time Complexity**: O(1)

#### `get(String key)`

- Retrieves value for given key
- Marks key as most recently used
- Returns `null` if key not found
- **Time Complexity**: O(1)

#### `size()`

- Returns current number of items in cache
- **Time Complexity**: O(1)

#### `displayCache()`

- Prints current cache state (MRU → LRU order)
- Useful for debugging and visualization

## 🧪 Test Results

The implementation includes a comprehensive test suite that validates:

### Test 1: Basic Operations ✅

- Key-value storage and retrieval
- Cache MISS handling for non-existent keys
- Proper MRU → LRU ordering

### Test 2: Capacity Overflow ✅

- LRU eviction when capacity is exceeded
- Correct eviction of least recently used items
- Cache size maintenance at capacity limit

### Test 3: Update Existing Key ✅

- Updating existing key values
- Moving updated items to MRU position

### Test 4: Access Pattern Testing ✅

- Access order affects LRU eviction
- Recently accessed items are protected from eviction

### Test 5: Edge Cases ✅

- Empty cache operations
- Single item handling
- Null input validation with proper error messages

### Test 6: Custom Capacity ✅

- Custom capacity constructor
- Smaller cache size handling
- Invalid capacity validation

## 📊 Sample Output

```
1:57:28: Executing ':org.example.Main.main()'…

Starting Gradle Daemon...
Gradle Daemon started in 669 ms
> Task :compileJava UP-TO-DATE
> Task :processResources NO-SOURCE
> Task :classes UP-TO-DATE

> Task :org.example.Main.main()
=== LRU Cache Test Suite ===

--- Test 1: Basic Operations ---
Added to cache: name = John
Added to cache: age = 25
Added to cache: city = NYC
Cache state (MRU -> LRU): [city:NYC] [age:25] [name:John] (Size: 3/3)
Cache HIT for key: name
Removed from cache: name
Added to cache: name = John
Get 'name': John
Cache HIT for key: age
Removed from cache: age
Added to cache: age = 25
Get 'age': 25
Cache MISS for key: nonexistent
Get 'nonexistent': null
Cache state (MRU -> LRU): [age:25] [name:John] [city:NYC] (Size: 3/3)

--- Test 2: Capacity Overflow ---
Added to cache: first = 1
Added to cache: second = 2
Added to cache: third = 3
Cache state (MRU -> LRU): [third:3] [second:2] [first:1] (Size: 3/3)
Adding 4th item (should evict 'first'):
Added to cache: fourth = 4
Cache overflow! Removing LRU item: first
Removed from cache: first
Cache state (MRU -> LRU): [fourth:4] [third:3] [second:2] (Size: 3/3)
Cache MISS for key: first
Trying to get evicted 'first': null
Cache HIT for key: fourth
Removed from cache: fourth
Added to cache: fourth = 4
Getting 'fourth': 4

--- Test 3: Update Existing Key ---
Added to cache: user = Alice
Added to cache: role = admin
Cache state (MRU -> LRU): [role:admin] [user:Alice] (Size: 2/3)
Updating 'user' from 'Alice' to 'Bob':
Key 'user' already exists, updating...
Removed from cache: user
Added to cache: user = Bob
Cache state (MRU -> LRU): [user:Bob] [role:admin] (Size: 2/3)
Cache HIT for key: user
Removed from cache: user
Added to cache: user = Bob
Get updated 'user': Bob

--- Test 4: Access Pattern Testing ---
Added to cache: A = Apple
Added to cache: B = Banana
Added to cache: C = Cherry
Cache state (MRU -> LRU): [C:Cherry] [B:Banana] [A:Apple] (Size: 3/3)
Accessing 'A' to make it most recent:
Cache HIT for key: A
Removed from cache: A
Added to cache: A = Apple
Cache state (MRU -> LRU): [A:Apple] [C:Cherry] [B:Banana] (Size: 3/3)
Adding 'D' (should evict 'B' which is now LRU):
Added to cache: D = Date
Cache overflow! Removing LRU item: B
Removed from cache: B
Cache state (MRU -> LRU): [D:Date] [A:Apple] [C:Cherry] (Size: 3/3)
Cache HIT for key: A
Removed from cache: A
Added to cache: A = Apple
Get 'A': Apple
Cache MISS for key: B
Get 'B': null

--- Test 5: Edge Cases ---
Cache MISS for key: empty
Get from empty cache: null
Cache state (MRU -> LRU): (Size: 0/3)
Added to cache: single = item
Cache state (MRU -> LRU): [single:item] (Size: 1/3)
Cache HIT for key: single
Removed from cache: single
Added to cache: single = item
Get single item: item
Cache state (MRU -> LRU): [single:item] (Size: 1/3)
Caught expected error for null key: Key and value cannot be null
Caught expected error for null value: Key and value cannot be null
Caught expected error for null get: Key cannot be null

--- Test 6: Custom Capacity ---
Added to cache: X = 1
Added to cache: Y = 2
Cache state (MRU -> LRU): [Y:2] [X:1] (Size: 2/2)
Added to cache: Z = 3
Cache overflow! Removing LRU item: X
Removed from cache: X
Cache state (MRU -> LRU): [Z:3] [Y:2] (Size: 2/2)
Cache MISS for key: X
Get 'X' (should be evicted): null
Cache HIT for key: Y
Removed from cache: Y
Added to cache: Y = 2
Get 'Y': 2
Cache HIT for key: Z
Removed from cache: Z
Added to cache: Z = 3
Get 'Z': 3
Caught expected error for invalid capacity: Capacity must be positive


=== All Tests Completed ===

BUILD SUCCESSFUL in 7s
2 actionable tasks: 1 executed, 1 up-to-date
1:57:36: Execution finished ':org.example.Main.main()'.
```

## 🚀 Quick Start

### Prerequisites

- Java 8 or higher
- Gradle 6.0 or higher

### Running the Project

1. **Clone the repository**

   ```bash
   git clone <repository-url>
   cd LRU
   ```

2. **Run the test suite**

   ```bash
   ./gradlew run
   ```

3. **Build the project**
   ```bash
   ./gradlew build
   ```

### Usage Example

```java
// Create LRU cache with default capacity (3)
LRU cache = new LRU();

// Add items
cache.put("user", "john_doe");
cache.put("email", "john@example.com");
cache.put("role", "admin");

// Retrieve items
String user = cache.get("user");        // Returns "john_doe"
String email = cache.get("email");      // Returns "john@example.com"

// Add more items (will evict LRU)
cache.put("department", "engineering"); // Evicts "user" (LRU)

// Check cache state
cache.displayCache(); // Shows current cache contents
```

## 🔧 Customization

### Custom Capacity

```java
// Create cache with capacity of 10
LRU largeCache = new LRU(10);
```

### Error Handling

```java
try {
    cache.put(null, "value"); // Throws IllegalArgumentException
} catch (IllegalArgumentException e) {
    System.out.println("Error: " + e.getMessage());
}
```

## 📈 Performance Characteristics

| Operation | Time Complexity | Space Complexity |
| --------- | --------------- | ---------------- |
| `get()`   | O(1)            | O(1)             |
| `put()`   | O(1)            | O(1)             |
| `size()`  | O(1)            | O(1)             |

## 🛠️ Implementation Details

### Data Structures Used

- **HashMap<String, Node>**: For O(1) key lookup
- **Doubly Linked List**: For O(1) insertion/deletion and order maintenance

### Key Design Decisions

1. **Dummy Head/Tail Nodes**: Simplify edge case handling
2. **Hybrid Approach**: Combines HashMap speed with linked list flexibility
3. **Move-to-Front Strategy**: Accessed items become most recent
4. **Lazy Eviction**: Items removed only when capacity exceeded

## 🧪 Testing

The project includes comprehensive tests covering:

- ✅ Basic operations (put/get)
- ✅ Capacity overflow and LRU eviction
- ✅ Key updates and access patterns
- ✅ Edge cases and error conditions
- ✅ Custom capacity configurations

Run tests with:

```bash
./gradlew test
```
