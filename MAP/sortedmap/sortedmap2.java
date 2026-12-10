package MAP.sortedmap;

import java.util.SortedMap;
import java.util.TreeMap;

public class sortedmap2 {

    // same code but sorting is done with the comparator
    public static void main(String[] args) {
        SortedMap<Integer, String> map1 = new TreeMap<>((a,b) -> b - a);

        map1.put(91 , "vivek");
        map1.put(89, "mohit");
        map1.put(93, "yash");
        map1.put( 90 ,"Ayushman");

        System.out.println(map1); // natural sorting way is accending
        // the above code show how we can sort it in decending order with the help of
        // comparator 
        
        
        map1.put( null ,"Ayushman");
//      if we give null in the key it will give us null pointer exception 
    }
    
}
