package MAP.Hashmap;

import java.util.HashMap;

public class Hashmapdemo4 {
    
    public static void main(String[] args) {
        HashMap<String, Integer> demo = new HashMap<>();
        demo.put("shubham", 91);
        demo.put("bob", 88);
        demo.put("akshit", 89);
 
        Integer res = demo.getOrDefault("yoyo ", 0);
        // the above function return the value if is presented in the hashmap or return 0
        // 0 is the defaut value we can give any other number to
        System.out.println(res);
        demo.putIfAbsent("Archesh", 80);
        System.out.println(demo);


        //ALL THE ABOVE METHOD CAN BE USED IN LINKEDHASHMAP     
        

    }
}
