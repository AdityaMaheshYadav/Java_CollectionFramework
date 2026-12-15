# Java Collection Framework Learning Repository

A comprehensive guide to learning Java Collection Framework with code examples, notes, and detailed explanations.

---

## Table of Contents

1. [Overview](#overview)
2. [Repository Structure](#repository-structure)
3. [ArrayList](#arraylist)
4. [LinkedList](#linkedlist)
5. [CopyOnWriteArrayList](#copyonwritearraylist)
6. [Vector](#vector)
7. [Stack](#stack)
8. [Map Interface](#map-interface)
   - [HashMap](#hashmap)
   - [LinkedHashMap](#linkedhashmap)
   - [Hashtable](#hashtable)
   - [SortedMap & TreeMap](#sortedmap--treemap)
   - [NavigableMap](#navigablemap)
   - [WeakHashMap](#weakhashmap)
   - [ConcurrentMap](#concurrentmap)
   - [ImmutableMap](#immutablemap)
   - [IdentityHashMap](#identityhashmap)
   - [EnumMap](#enummap)
9. [Comparison Table](#comparison-table)
10. [Best Practices](#best-practices)
11. [Learning Resources](#learning-resources)

---

## Overview

This repository contains well-organized code examples and notes for understanding Java's Collection Framework. Each folder focuses on a specific collection type with:
- Working code examples with detailed comments
- Concept explanation notes
- Time complexity analysis
- Interview questions and answers

---

## Repository Structure

```
Collection_Framework/
├── Arraylist/              # ArrayList examples and notes
├── CopyOnWriteArrayList/   # Thread-safe list implementation
├── linkedList/             # LinkedList implementation and types
├── Vector/                 # Synchronized dynamic array
├── Stack/                  # LIFO data structure
├── MAP/                    # All Map implementations
│   ├── Hashmap/
│   ├── linkedhashmap/
│   ├── HashTablemain/
│   ├── sortedmap/
│   ├── weakhashmap/
│   ├── ConcurrentMap/
│   ├── ImmutableMap/
│   ├── enum/
│   └── identityhashmap.java
└── Roadmap                 # 30-day Java learning roadmap
```

---

## ArrayList

**Location:** `Arraylist/`

### What is ArrayList?
ArrayList is a resizable array implementation of the `List` interface. Unlike regular arrays with fixed size, ArrayList can grow and shrink dynamically.

### Key Features
- **Dynamic Resizing:** Automatically grows when elements are added
- **Zero-based Indexing:** Elements accessed by index starting from 0
- **Not Synchronized:** Not thread-safe by default
- **Allows Duplicates:** Can store duplicate elements
- **Allows Null:** Can store null values

### Internal Working

#### Initial Capacity
- Default initial capacity: **10**
- When capacity is exceeded, it grows by **1.5x** (new capacity = old capacity * 1.5)

#### Resizing Process
1. **Check Capacity:** Before adding, checks if internal array has space
2. **Resize if Full:** Creates new array with 1.5x capacity
3. **Copy Elements:** All elements copied to new array (O(n) operation)
4. **Add Element:** New element added, size incremented

### Code Examples

#### ArrayList1.java - Basic Operations & Comparator
```java
// Declaration
ArrayList<Integer> arr = new ArrayList<Integer>();
// Or using parent interface
List<Integer> arr = new ArrayList<Integer>();

// Basic operations
arr.add(1);                    // Add element
arr.get(2);                    // Get element at index 2
arr.size();                    // Get size
arr.contains(80);              // Check if element exists
arr.remove(2);                 // Remove element at index 2
arr.add(2, 34);                // Insert at specific index
arr.set(0, 23);                // Replace element at index

// Custom initial capacity
ArrayList<Integer> list = new ArrayList<>(20);  // Capacity = 20
```

#### Using Comparator for Custom Sorting
```java
// Method 1: Implementing Comparator interface
class StringLengthComparator implements Comparator<String> {
    @Override
    public int compare(String s1, String s2) {
        return Integer.compare(s1.length(), s2.length());
    }
}

List<String> words = Arrays.asList("banana", "apple", "date");
words.sort(new StringLengthComparator());

// Method 2: Using Lambda expression
words.sort((a, b) -> a.length() - b.length());  // Ascending by length
words.sort((a, b) -> b.length() - a.length());  // Descending by length

// Method 3: Using Comparator.comparing()
Comparator<Student> comparator = Comparator.comparing(Student::getGpa).reversed();
students.sort(comparator);
```

#### ArrayList2.java - Sorting Custom Objects
```java
// Sorting students by GPA using lambda
students.sort((o1, o2) -> {
    if (o1.getGpa() - o2.getGpa() > 0) return 1;
    else if (o1.getGpa() - o2.getGpa() < 0) return -1;
    else return 0;
});

// Or using method reference
Comparator<Student> comparator = Comparator.comparing(Student::getGpa)
                                          .reversed()
                                          .thenComparing(Student::getName);
```

### Time Complexity

| Operation | Best Case | Worst Case |
|-----------|-----------|------------|
| get(index) | O(1) | O(1) |
| add(element) | O(1) | O(n) when resizing |
| add(index, element) | O(n) | O(n) |
| remove(index) | O(n) | O(n) |
| contains(element) | O(n) | O(n) |

### Interview Question
**Q: What is the difference between capacity and size?**
- **Capacity:** Size of the internal array (default 10). Determines how many elements can be stored before resizing.
- **Size:** Number of actual elements stored in the list.

---

## LinkedList

**Location:** `linkedList/`

### What is LinkedList?
LinkedList stores elements in nodes where each node contains:
1. **Data:** The actual value
2. **Pointer/Reference:** Address of the next node (and previous node in doubly linked list)

### Types of LinkedList

| Type | Structure | Traversal | Use Case |
|------|-----------|-----------|----------|
| **Singly Linked List** | Node has data + next pointer | Forward only | Stacks, simple implementations |
| **Doubly Linked List** | Node has data + next + prev pointers | Bidirectional | Browser history, undo/redo |
| **Circular Linked List** | Last node points to first | Continuous loop | Round-robin scheduling, playlists |
| **Circular Doubly Linked List** | Doubly + circular | Bidirectional + continuous | Advanced navigation, buffers |

### Java's LinkedList
Java's `LinkedList` class implements a **Doubly Linked List**.

### Code Examples

#### linkedlist1.java - Custom Node Implementation
```java
class Node {
    public int value;
    public Node next;  // Reference to next node
}

// Creating nodes manually
Node node1 = new Node();
Node node2 = new Node();
node1.value = 1;
node2.value = 2;
node1.next = node2;
node2.next = null;
```

#### linkedlist2.java - Using Java's LinkedList Class
```java
LinkedList<Integer> linkedList = new LinkedList<>();

linkedList.add(1);                // Add to end
linkedList.addFirst(0);           // Add to beginning - O(1)
linkedList.addLast(4);            // Add to end - O(1)
linkedList.get(2);                // Get by index - O(n)
linkedList.getFirst();            // Get first - O(1)
linkedList.getLast();             // Get last - O(1)
linkedList.removeIf(x -> x%2 == 0);  // Remove with condition
```

### ArrayList vs LinkedList

| Aspect | ArrayList | LinkedList |
|--------|-----------|------------|
| Memory | Continuous | Non-continuous |
| get(index) | O(1) | O(n) |
| Insert at end | O(1) amortized | O(1) |
| Insert at beginning | O(n) | O(1) |
| Delete from middle | O(n) shifting | O(1) if node reference available |
| Memory overhead | Less | More (stores pointers) |

---

## CopyOnWriteArrayList

**Location:** `CopyOnWriteArrayList/`

### What is CopyOnWriteArrayList?
A thread-safe variant of ArrayList where all write operations (add, set, remove) create a new copy of the underlying array.

### How It Works
- **Read Operations:** Fast and direct, no locking required
- **Write Operations:** Creates a new copy of the array, modifies it, then updates the reference

### When to Use
- Read operations are much more frequent than write operations
- Concurrent read and write operations are needed
- Avoiding `ConcurrentModificationException` is required

### Code Example (First.java)
```java
// This would throw ConcurrentModificationException with LinkedList
LinkedList<String> shoppingList = new LinkedList<>();
shoppingList.add("Milk");
shoppingList.add("eggs");
for (String item : shoppingList) {
    if (item.equals("eggs")) {
        shoppingList.add("butter");  // ERROR: ConcurrentModificationException
    }
}

// CopyOnWriteArrayList handles this safely
List<String> shoppingList = new CopyOnWriteArrayList<>();
shoppingList.add("Milk");
shoppingList.add("eggs");
for (String item : shoppingList) {
    if (item.equals("eggs")) {
        shoppingList.add("butter");  // Works fine!
    }
}
```

### Performance Considerations
- **Read-heavy workloads:** Excellent performance
- **Write-heavy workloads:** Poor performance (copying on every write)
- **Memory overhead:** Each write creates a new array

---

## Vector

**Location:** `Vector/`

### What is Vector?
Vector is a legacy class (JDK 1.0) that implements a dynamic array similar to ArrayList, but is **synchronized** (thread-safe).

### Key Features
- **Synchronized:** All methods are thread-safe
- **Legacy Class:** Pre-dates Collections Framework
- **Dynamic Growth:** Capacity doubles when exceeded (vs ArrayList's 1.5x)
- **Capacity Control:** Can check and set capacity explicitly

### Constructors
```java
Vector<Integer> v1 = new Vector<>();           // Default capacity: 10
Vector<Integer> v2 = new Vector<>(5);          // Initial capacity: 5
Vector<Integer> v3 = new Vector<>(10, 3);      // Capacity: 10, increment: 3
Vector<Integer> v4 = new Vector<>(someList);   // From another collection
```

### Code Example (vector1.java)
```java
Vector<Integer> vector = new Vector<>();
System.out.println(vector.capacity());         // 10 (default)

Vector<Integer> vector3 = new Vector<>(10, 3); // When full, grows by 3
vector3.capacity();                            // 10 initially
// After adding 11 elements:
vector3.capacity();                            // 13 (10 + 3)
```

### Vector vs ArrayList

| Feature | Vector | ArrayList |
|---------|--------|-----------|
| Synchronization | Yes (thread-safe) | No |
| Performance | Slower (locking overhead) | Faster |
| Growth Factor | 2x (doubles) | 1.5x |
| Legacy | Yes (JDK 1.0) | No (JDK 1.2) |
| Capacity Method | `capacity()` available | Not available |

### When to Use
Use Vector in multi-threaded environments where thread safety is required. For single-threaded applications, ArrayList is preferred.

---

## Stack

**Location:** `Stack/`

### What is Stack?
Stack is a LIFO (Last In, First Out) data structure that extends Vector, making it synchronized and thread-safe.

### Basic Operations
| Method | Description |
|--------|-------------|
| `push(element)` | Add element to top |
| `pop()` | Remove and return top element |
| `peek()` | View top element without removing |
| `isEmpty()` | Check if stack is empty |
| `size()` | Get number of elements |
| `search(element)` | Find element's position (1-based from top) |

### Code Examples

#### stack1.java - Using Stack Class
```java
Stack<Integer> stack = new Stack<>();
stack.push(1);
stack.push(2);
stack.push(3);

System.out.println(stack);        // [1, 2, 3]
stack.pop();                      // Removes 3
stack.peek();                     // Returns 2 (top element)
stack.isEmpty();                  // false
stack.search(3);                  // Returns position from top (1-based)
```

#### stack2.java - Using LinkedList as Stack
```java
LinkedList<Integer> stack = new LinkedList<>();
stack.addLast(1);                 // push
stack.addLast(2);
stack.getLast();                  // peek
stack.removeLast();               // pop
```

#### stack3.java - Using ArrayList as Stack
```java
ArrayList<Integer> stack = new ArrayList<>();
stack.add(1);                     // push
stack.get(stack.size() - 1);      // peek
stack.remove(stack.size() - 1);   // pop
// Note: No built-in stack methods - not recommended
```

### Stack Implementations Comparison

| Implementation | Built-in Methods | Thread Safety | Recommendation |
|----------------|------------------|---------------|----------------|
| Stack class | Yes (push, pop, peek) | Yes (synchronized) | Use for thread safety |
| LinkedList | Yes (addLast, removeLast) | No | Use for single-threaded |
| ArrayList | No | No | Not recommended |

---

## Map Interface

**Location:** `MAP/`

### What is Map?
Map is an interface that stores data in **key-value pairs**. It does NOT extend the Collection interface.

### Key Characteristics
- **Unique Keys:** Each key can map to only one value
- **No Duplicate Keys:** Adding a duplicate key replaces the old value
- **Value Can Be Duplicate:** Multiple keys can have the same value

### Map Hierarchy
```
Map (interface)
├── HashMap
│   └── LinkedHashMap
├── Hashtable (legacy)
├── SortedMap (interface)
│   └── NavigableMap (interface)
│       └── TreeMap
├── ConcurrentMap (interface)
│   ├── ConcurrentHashMap
│   └── ConcurrentSkipListMap
├── WeakHashMap
├── IdentityHashMap
├── EnumMap
└── Immutable Map (via Collections.unmodifiableMap())
```

---

## HashMap

**Location:** `MAP/Hashmap/`

### What is HashMap?
HashMap is the most commonly used Map implementation, storing key-value pairs using a hash table.

### Internal Structure

#### Node Structure
```java
class Node<K, V> {
    final int hash;      // Hash code of the key
    final K key;         // The key
    V value;             // The value
    Node<K, V> next;     // Pointer to next node (for collisions)
}
```

#### How Data is Stored
1. **Hash the Key:** Key passed through hash function to generate hash code
2. **Calculate Index:** `index = hashCode % arraySize`
3. **Store in Bucket:** Key-value pair stored at calculated index

#### How Data is Retrieved
1. **Hash the Key:** Same hash function applied
2. **Find Index:** Same calculation
3. **Search Bucket:** Traverse linked list at index to find matching key

### Collision Handling
When multiple keys hash to the same index:
- **Before Java 8:** Stored as LinkedList (O(n) lookup in bucket)
- **After Java 8:** Uses balanced tree if bucket has >8 elements (O(log n) lookup)

### Resizing (Rehashing)
- **Default Capacity:** 16 buckets
- **Load Factor:** 0.75 (75%)
- **Threshold:** 16 × 0.75 = 12 elements
- When elements exceed threshold:
  1. Array size doubles (16 → 32)
  2. All elements rehashed to new positions

### Code Examples

#### Hashmapdemo.java - Basic Operations
```java
HashMap<Integer, String> map = new HashMap<>();
map.put(1, "Shubham");
map.put(2, "Akshit");

String value = map.get(1);              // "Shubham"
map.containsKey(1);                     // true
map.containsValue("Shubham");           // true

// Iterating through keys
Set<Integer> keys = map.keySet();
for (int key : keys) {
    System.out.println(map.get(key));
}
```

#### Hashmapdemo4.java - Additional Methods
```java
HashMap<String, Integer> map = new HashMap<>();
map.put("shubham", 91);

// Returns value if exists, else default (0)
Integer res = map.getOrDefault("unknown", 0);

// Put only if key doesn't exist
map.putIfAbsent("Archesh", 80);
```

### Key Features
- **Not Synchronized:** Not thread-safe
- **Allows Null:** One null key, multiple null values
- **No Order:** Does not maintain insertion order
- **Performance:** O(1) for get/put (assuming good hash distribution)

### Time Complexity

| Operation | Average | Worst Case |
|-----------|---------|------------|
| put() | O(1) | O(n) |
| get() | O(1) | O(n) |
| remove() | O(1) | O(n) |
| containsKey() | O(1) | O(n) |

---

## LinkedHashMap

**Location:** `MAP/linkedhashmap/`

### What is LinkedHashMap?
LinkedHashMap extends HashMap and maintains a doubly-linked list running through all entries, preserving **insertion order**.

### Internal Structure
- Maintains HashMap's hash table for O(1) operations
- Additionally maintains a doubly-linked list for order
- Each entry has `before` and `after` pointers

### Code Example (linkedhashmap.java)
```java
// HashMap - No guaranteed order
HashMap<String, Integer> hashMap = new HashMap<>();
hashMap.put("orange", 1);
hashMap.put("apple", 2);
hashMap.put("banana", 3);
// Output order: unpredictable

// LinkedHashMap - Maintains insertion order
LinkedHashMap<String, Integer> linkedMap = new LinkedHashMap<>();
linkedMap.put("orange", 10);
linkedMap.put("apple", 20);
linkedMap.put("banana", 30);
// Output order: orange, apple, banana (insertion order)

// Iterating
for (Map.Entry<String, Integer> entry : linkedMap.entrySet()) {
    System.out.println(entry.getKey() + ":" + entry.getValue());
}
```

### HashMap vs LinkedHashMap

| Feature | HashMap | LinkedHashMap |
|---------|---------|---------------|
| Order | Not maintained | Insertion order maintained |
| Memory | Less | More (linked list overhead) |
| Performance | Slightly faster | Slightly slower |
| Use Case | When order doesn't matter | When order matters |

---

## Hashtable

**Location:** `MAP/HashTablemain/`

### What is Hashtable?
Hashtable is a **legacy class** (JDK 1.0) that implements a synchronized (thread-safe) map.

### Key Features
- **Synchronized:** Thread-safe (entire table locked for operations)
- **No Nulls:** Neither keys nor values can be null
- **Legacy Class:** Pre-dates Collections Framework
- **Replaced By:** ConcurrentHashMap for better performance

### Code Example (hashtable1.java)
```java
Hashtable<Integer, String> hashtable = new Hashtable<>();
hashtable.put(1, "Apple");
hashtable.put(3, "mango");
hashtable.put(4, "banana");
// hashtables.put(null, "test");  // NullPointerException!
```

### Hashtable vs HashMap vs ConcurrentHashMap

| Feature | Hashtable | HashMap | ConcurrentHashMap |
|---------|-----------|---------|-------------------|
| Thread Safe | Yes | No | Yes |
| Lock Granularity | Whole table | N/A | Bucket-level |
| Null Keys/Values | No | Yes | No |
| Performance | Slowest | Fastest | Fast (concurrent) |
| Recommended | Legacy - avoid | Single-threaded | Multi-threaded |

### Locking Mechanism Comparison
- **Hashtable:** Locks entire table for every operation
- **ConcurrentHashMap:** Locks only the specific bucket being modified; reads are lock-free

---

## SortedMap & TreeMap

**Location:** `MAP/sortedmap/`

### What is SortedMap?
SortedMap is an interface that extends Map and guarantees entries are sorted by keys in natural order or by a specified Comparator.

### TreeMap
TreeMap is the primary implementation of SortedMap, using a **Red-Black Tree** (self-balancing binary search tree).

### Code Examples

#### sortedmap1.java - Basic Usage
```java
SortedMap<String, Integer> map = new TreeMap<>();
map.put("vivek", 91);
map.put("mohit", 89);
map.put("yash", 93);
map.put("Ayushman", 90);
// Sorted alphabetically by key: {Ayushman=90, mohit=89, vivek=91, yash=93}

SortedMap<Integer, String> map1 = new TreeMap<>();
map1.put(91, "vivek");
map1.put(89, "mohit");
// Sorted numerically: {89=mohit, 91=vivek}

// Special methods
map1.firstKey();              // Smallest key: 89
map1.lastKey();               // Largest key: 93
map1.headMap(91);             // Keys less than 91: {89=mohit, 90=Ayushman}
map1.tailMap(91);             // Keys >= 91: {91=vivek, 93=yash}
```

#### sortedmap2.java - Custom Sorting with Comparator
```java
// Sort in descending order
SortedMap<Integer, String> map = new TreeMap<>((a, b) -> b - a);
map.put(91, "vivek");
map.put(89, "mohit");
// Output: {93=yash, 91=vivek, 90=Ayushman, 89=mohit}

// Note: TreeMap does NOT allow null keys
map.put(null, "test");  // NullPointerException!
```

### Internal Working
- Uses Red-Black Tree (self-balancing BST)
- Guaranteed O(log n) for all operations
- Keys must implement Comparable or Comparator must be provided

### Time Complexity

| Operation | TreeMap |
|-----------|---------|
| put() | O(log n) |
| get() | O(log n) |
| remove() | O(log n) |
| firstKey() | O(log n) |
| lastKey() | O(log n) |

---

## NavigableMap

**Location:** `MAP/sortedmap/navigablemap.java`

### What is NavigableMap?
NavigableMap extends SortedMap with additional navigation methods for finding closest matches and retrieving maps in reverse order.

### Code Example
```java
NavigableMap<Integer, String> map = new TreeMap<>();
map.put(1, "one");
map.put(3, "three");
map.put(5, "five");

// Navigation methods
map.ceilingKey(4);    // Returns 5 (smallest key >= 4)
map.lowerKey(4);      // Returns 3 (largest key < 4)
map.higherKey(3);     // Returns 5 (smallest key > 3)
map.floorKey(4);      // Returns 3 (largest key <= 4)

// Views
map.descendingMap();  // Returns map in reverse order
```

### Key Methods

| Method | Description |
|--------|-------------|
| `ceilingKey(key)` | Least key >= given key |
| `floorKey(key)` | Greatest key <= given key |
| `higherKey(key)` | Least key > given key |
| `lowerKey(key)` | Greatest key < given key |
| `descendingMap()` | Reverse order view |

---

## WeakHashMap

**Location:** `MAP/weakhashmap/`

### What is WeakHashMap?
WeakHashMap stores keys as **Weak References**, allowing the Garbage Collector to remove entries when keys are no longer referenced elsewhere.

### Understanding References

| Reference Type | When GC'd? | Use Case |
|----------------|------------|----------|
| **Strong** (default) | Only when no references exist | Normal coding |
| **Soft** | When JVM urgently needs memory | Memory-sensitive caches |
| **Weak** | Immediately on next GC cycle | Preventing memory leaks |
| **Phantom** | Already collected; tracks cleanup | Post-mortem cleanup |

### Code Example (weakreference1.java & weakreference2.java)
```java
// Strong Reference - Not eligible for GC
Phone phone = new Phone("apple", "16 pro max");
phone = null;  // Now eligible for GC

// Weak Reference - Can be GC'd anytime
WeakReference<Phone> weakPhone = new WeakReference<>(new Phone("apple", "16 pro max"));
System.out.println(weakPhone.get());  // May return null after GC
```

### Why Use WeakHashMap?
1. **Preventing Memory Leaks:** Cache entries automatically removed when keys are no longer used
2. **Memory-Sensitive Caching:** No manual cleanup required
3. **Temporary Metadata Storage:** Associated data cleared automatically

### Example Use Case
```java
WeakHashMap<Key, Metadata> cache = new WeakHashMap<>();
cache.put(tempKey, metadata);
// When tempKey is no longer referenced elsewhere, entry auto-removed
```

---

## ConcurrentMap

**Location:** `MAP/ConcurrentMap/`

### What is ConcurrentMap?
ConcurrentMap is an interface for thread-safe maps with better concurrency than Hashtable. ConcurrentHashMap is its primary implementation.

### Evolution of ConcurrentHashMap

#### Java 7 - Segment-Based Locking
- Map divided into 16 segments (smaller HashMaps)
- Each segment has its own lock
- Only the segment being modified is locked

#### Java 8+ - Compare-And-Swap (CAS)
- No segmentation
- Lock-free reads
- Locking only during:
  - Resizing
  - Collisions (synchronized on bucket head)

### CAS (Compare-And-Swap) Approach
```
Thread A wants to change x from 42 to 50:
1. Read current value of x
2. Compare: Is x still 42?
   - Yes: Change to 50
   - No: Retry from step 1
```

### Code Example (Concurrenmap1.java)
```java
// Various ways to declare
ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();
// Or: ConcurrentMap<String, Integer> map = new ConcurrentHashMap<>();
// Or: Map<String, Integer> map = new ConcurrentHashMap<>();

map.put("key", 1);
map.get("key");
// Thread-safe without explicit synchronization
```

### Resizing Difference
- **HashMap:** Array doubles, all elements rehashed at once
- **ConcurrentHashMap:** Incremental resizing - transfers elements gradually

### When to Use
- Multi-threaded environments
- High concurrency requirements
- When both read and write operations are frequent

---

## ImmutableMap

**Location:** `MAP/ImmutableMap/`

### What is ImmutableMap?
An ImmutableMap cannot be modified after creation - no add, remove, or update operations allowed.

### Creating Immutable Maps
```java
// Method 1: From existing map
Map<String, Integer> mutableMap = new HashMap<>();
mutableMap.put("A", 1);
mutableMap.put("B", 2);

Map<String, Integer> immutableMap = Collections.unmodifiableMap(mutableMap);

// Attempting modification throws UnsupportedOperationException
immutableMap.put("C", 3);  // UnsupportedOperationException!
```

### Use Cases
- Configuration data that shouldn't change
- Constants
- Thread-safe sharing (no synchronization needed)
- Returning read-only views

---

## IdentityHashMap

**Location:** `MAP/identityhashmap.java`

### What is IdentityHashMap?
IdentityHashMap uses **reference equality** (`==`) instead of `equals()` method for comparing keys.

### Code Example
```java
String key1 = new String("key");
String key2 = new String("key");

// Regular HashMap - uses equals()
Map<String, Integer> hashMap = new HashMap<>();
hashMap.put(key1, 1);
hashMap.put(key2, 2);
System.out.println(hashMap);  // {key=2} - Same key, value replaced

// IdentityHashMap - uses ==
Map<String, Integer> identityMap = new IdentityHashMap<>();
identityMap.put(key1, 1);
identityMap.put(key2, 2);
System.out.println(identityMap);  // {key=2, key=1} - Different keys!
```

### When to Use
- When object identity matters more than logical equality
- Implementing object canonicalization
- Memory management scenarios

---

## EnumMap

**Location:** `MAP/enum/`

### What is EnumMap?
EnumMap is a specialized Map for enum keys, providing excellent performance and type safety.

### Benefits
- Extremely fast (uses array internally)
- Type-safe for enum keys
- Memory efficient
- Maintains natural order of enum constants

### Usage (when implemented)
```java
enum Day { MONDAY, TUESDAY, WEDNESDAY }

EnumMap<Day, String> map = new EnumMap<>(Day.class);
map.put(Day.MONDAY, "Start of week");
map.put(Day.TUESDAY, "Second day");
```

---

## Comparison Table

### List Implementations

| Feature | ArrayList | LinkedList | Vector | CopyOnWriteArrayList |
|---------|-----------|------------|--------|----------------------|
| Thread Safe | No | No | Yes | Yes |
| get(index) | O(1) | O(n) | O(1) | O(1) |
| Insert at end | O(1)* | O(1) | O(1)* | O(n) copy |
| Insert at start | O(n) | O(1) | O(n) | O(n) copy |
| Memory | Low | High | Low | High |
| Best For | Fast access | Frequent insert/delete | Legacy/thread-safe | Read-heavy concurrent |

### Map Implementations

| Feature | HashMap | LinkedHashMap | TreeMap | ConcurrentHashMap | Hashtable |
|---------|---------|---------------|---------|-------------------|-----------|
| Thread Safe | No | No | No | Yes | Yes |
| Order | None | Insertion | Sorted | None | None |
| Null Keys | 1 | 1 | No | No | No |
| Null Values | Yes | Yes | Yes | No | No |
| get/put | O(1) | O(1) | O(log n) | O(1) | O(1) |
| Best For | General purpose | Ordered access | Sorted keys | Concurrent | Legacy |

---

## Best Practices

### Choosing the Right Collection

1. **Need fast random access?** → ArrayList
2. **Need fast insertion/deletion at ends?** → LinkedList
3. **Need thread-safe list?** → CopyOnWriteArrayList (read-heavy) or Vector (legacy)
4. **Need key-value pairs?** → Map
5. **Need sorted keys?** → TreeMap
6. **Need insertion order in map?** → LinkedHashMap
7. **Need thread-safe map?** → ConcurrentHashMap
8. **Need memory-sensitive cache?** → WeakHashMap
9. **Need LIFO structure?** → Stack

### Performance Tips

1. **Set initial capacity** when size is known:
   ```java
   ArrayList<Integer> list = new ArrayList<>(1000);  // Avoids resizing
   HashMap<String, Integer> map = new HashMap<>(64, 0.75f);
   ```

2. **Use appropriate load factor** for HashMap:
   - Lower load factor (e.g., 0.5) → More memory, fewer collisions
   - Higher load factor (e.g., 0.9) → Less memory, more collisions

3. **Avoid frequent resizing:**
   - Vector doubles capacity (expensive for large collections)
   - ArrayList grows by 1.5x

4. **Use LinkedList for stacks** in single-threaded apps:
   ```java
   LinkedList<Integer> stack = new LinkedList<>();
   stack.addLast(item);    // push
   stack.removeLast();     // pop
   stack.getLast();        // peek
   ```

---

## Learning Resources

### Video Courses
1. **Java Full Course by Anuj Bhaiya:** https://www.youtube.com/watch?v=NNLoi8QzaY
2. **Java Full Course by Bro Code:** https://www.youtube.com/watch?v=xk4_1vDrzzo
3. **Java Full Course by Prashant Sir (Deep Dive):**
   - Part 1: https://www.youtube.com/watch?v=PymbRTMb4hY
   - Part 2: https://www.youtube.com/watch?v=nNLgygSl-rE

### Official Documentation
- Java Collections Framework: https://docs.oracle.com/javase/tutorial/collections/

---

## Author Notes

This repository follows a structured learning path:
1. Start with ArrayList basics
2. Understand LinkedList and its variants
3. Learn thread-safe collections
4. Master Map and all its implementations
5. Practice with code examples in each folder

Each folder contains:
- Working Java code with detailed comments
- Notes files (.text/.txt) with concept explanations
- Interview-relevant information

---


