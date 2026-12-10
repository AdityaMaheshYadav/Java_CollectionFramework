package MAP.weakhashmap;

public class weakhashmap1 {


    
}
// A WeakHashMap is a specialized Map implementation in Java (java.util.WeakHashMap) where 
// keys are stored as Weak References, allowing the Garbage Collector to automatically 
// remove an entire key-value entry when its key is no longer referenced anywhere else in 
// your program.

// How It Works vs. a Normal HashMap

// • In a normal HashMap: Even if you set the external variable holding the key to null, the
//  HashMap itself still holds a Strong Reference to that key. The Garbage Collector cannot 
//  delete it, which can cause memory leaks.
// • In a WeakHashMap: The map holds a Weak Reference to the key. As soon as no strong 
// references point to that key outside the map, the key becomes eligible for garbage 
// collection. On the next GC cycle, the JVM deletes the key and WeakHashMap automatically 
// discards the associated value.

// Why It Is Used

// WeakHashMap is primarily used for memory-sensitive caching and storing temporary metadata:
// 1. Preventing Memory Leaks in Caches: If you cache extra data tied to short-lived objects 
// (like user sessions, loaded images, or temporary configurations), you don't have to 
// manually write cleanup code to delete old entries. Once the main object is discarded by 
// your app, the cache cleans itself up.




//15:00