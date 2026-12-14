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

// read operation : do not require locking unless there is a write operation happening on the 
// same segment 

//write operation(like put and update): locking take place 



// HOW THE SAME THING HAPPEN IN JAVA 8 -----> no segmentaion take place , so here we use 
// Compare-And-Swap approch -----> here no locking takes place except the resizing is taking place
// of hashmap or Collision occur then there will be locking 

// Explanation of Compare And Swap approch with the example
// let say x = 42 in Thread A 
// Thread A work is to make x to 50 
// step 1  During the compare-and-swap approch during comparing it check if the value of x is still  42
// from the last time i saw it 
// so if x is still 42, then change it to 50 else dont change and retry to step 1




// HOW RESIZING PROCESS OF HASHMAP AND CONCURRENT HASHMAP IS DIFFERENT ----->
// in the internal array of the hashmap get double when the number of element increases 
// when threashold is passed

// but in concurrent hashmap it internal array dont get double in place of it incremental resizing 
// takes place 