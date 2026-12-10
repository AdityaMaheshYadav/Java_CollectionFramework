package MAP.linkedhashmap;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class linkedhashmap {
    public static void main(String[] args) {
        // declare in the same way as hashmap 
        // LinkedHashMap<String, Integer> linked = new LinkedHashMap<>();
        // linkedhashmap is subclass of hashemap which means it extend the hashmap

        HashMap<String, Integer> demo = new HashMap<>();
        demo.put("orange", 1);
        demo.put("apple", 2);
        demo.put("banana", 3);

        // how to iterate it
        for (Map.Entry<String, Integer> entry : demo.entrySet()) {
            System.out.println(entry.getKey() + ":" + entry.getValue());
        }



        LinkedHashMap<String, Integer> linked = new LinkedHashMap<>();
        linked.put("orange", 10);
        linked.put("apple", 20);
        linked.put("banana", 30);

         for (Map.Entry<String, Integer> entry : linked.entrySet()) {
            System.out.println(entry.getKey() + ":" + entry.getValue());
        }
    }
    // DIFFERENCE BETWEEN THE HASHMAP AND THE LINKED HASHMAP 
    // hashmap mei order nhi hota hai linkedhashmap mei hota hai matlab jis order me
    // input diya hai vo maintain hota hai 
}
