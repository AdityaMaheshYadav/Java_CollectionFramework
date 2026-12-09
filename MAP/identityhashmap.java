package MAP;

import java.util.HashMap;
import java.util.Map;

public class identityhashmap {

    public static void main(String[] args) {
        String key1 = new String("key");
        String key2 = new String("key");

        Map<String , Integer> demo = new HashMap<>();
        demo.put(key1 , 1); // key,1
        demo.put(key2 , 2);  // key ,2

        System.out.println(key1.equals(key2)); //3:45 identity wala 
        // iska answer yes hai isliye replace ho jayegi value 

        System.out.println(demo);
// 2:20 
    }
    
}
// iska video baki hai 3:45 se 