package MAP.ConcurrentMap;

import java.util.concurrent.ConcurrentHashMap;

public class Concurrenmap1 {

    public static void main(String[] args) {
        // the concurrentmap extends the map 
        // ConcurrentMap is an interface in the java.util.concurrent package, 
        // and ConcurrentHashMap is its primary implementation class.
        

        //Declare in the same way as hashmap 
        ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();
        // or  ConcurrentMap<String, Integer> map = new ConcurrentHashMap<>();
        // or  Map<String, Integer> map = new ConcurrentHashMap<>();
    }
    
}
// HOW DOES CONCURRENT HASHMAP WORKS ----->
// IN JAVA 7 it work on segment based locking ---- means the map will divided into 
// segments ---- by default in 16 segment ---- bol sakte hai smaller hashmap ban jata hai

// in each 16 segment there is independent locking because they have there own lock
// only the segment being written to or read from is locked