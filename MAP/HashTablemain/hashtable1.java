package MAP.HashTablemain;

import java.util.Hashtable;

public class hashtable1 {

    public static void main(String[] args) {
        
        Hashtable<Integer, String> hashtable = new Hashtable<>(); 
      // ye apn use nhi krte hai hashtable ki baat kr rha hu
        
      hashtable.put(1,"Apple");
      hashtable.put(3,"mango");
      hashtable.put(4,"banana");
      hashtable.put(5,"strawberry");

      System.out.println(hashtable);

    }
    // ///////////////////// why does it print the element in the decending order
    // 3.15 
}
