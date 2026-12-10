package MAP.Hashmap;
import java.util.HashMap;
import java.util.Set;


class HashMapdemo {
    public static void main(String[] args) {
        //Syntax
        // HashMap<k,v> hashmapdemo = new HashMap<>();
        HashMap<Integer,String> hashmapdemo = new HashMap<>();

        hashmapdemo.put(1, "Shubham");
        hashmapdemo.put(2, "Akshit");
        hashmapdemo.put(3, "Neha");
        hashmapdemo.put(4, "Panda");
        hashmapdemo.put(5, "Lion");

        System.out.println(hashmapdemo);
        
        String Student = hashmapdemo.get(5);
        System.out.println(Student);

        String Student1 = hashmapdemo.get(567);

        System.out.println(Student1);

        // check if the key present in the hashmap or not with containskey method
        System.out.println(hashmapdemo.containsKey(3));
        // same way we can check the value
        System.out.println(hashmapdemo.containsValue("panda"));
         
        // how to use loop
        Set<Integer> keys = hashmapdemo.keySet();
        for(int i : keys) {
            System.out.println(hashmapdemo.get(i)); //9:45 iteration 
        }
        
    }
}