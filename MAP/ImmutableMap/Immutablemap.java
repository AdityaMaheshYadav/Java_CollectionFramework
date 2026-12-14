package MAP.ImmutableMap;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Immutablemap {
    // in immutablemap we can't change or modified the content of it once it is instantiated
    // we cannot add , remove , update once it is instantiated 
    
    
    // we use unmodifiablemap() method when we want to change the map into immutable map
    // as shown below 
    public static void main(String[] args) {
        
    Map<String, Integer> map1 = new HashMap<>();
    map1.put("A",1);
    map1.put("b",2);

    Map<String, Integer> map2 = Collections.unmodifiableMap(map1);
    System.out.println(map1);
    System.out.println(map2);
    
    // what type of exception come when we try to modify it 
    map2.put("c",3);
    
}

}