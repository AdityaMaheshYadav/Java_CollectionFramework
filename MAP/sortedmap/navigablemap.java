package MAP.sortedmap;

import java.util.NavigableMap;
import java.util.TreeMap;
public class navigablemap {

    public static void main(String[] args) {
        
        NavigableMap<Integer , String> navigableMap = new TreeMap<>();
        navigableMap.put(1, "one");
        navigableMap.put(5, "five");
        navigableMap.put(3, "three");
        
        System.out.println(navigableMap);
        System.out.println(navigableMap.ceilingKey(4));
        System.out.println(navigableMap.lowerKey(4));

    }
    
}
