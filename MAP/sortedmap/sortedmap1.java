package MAP.sortedmap;

import java.util.SortedMap;
import java.util.TreeMap;

public class sortedmap1 {  

    // sorted map is an interface and the treemap is its implementation 
    //SortedMap<String , Integer> sortedMap = new SortedMap<String,Integer>() {
    // jab hum isko sortedmap likhege tho new ke pass hum ko niche wali chize use krni hogi
    // that's way we use its implementation class treema in its place


    //     @Override
    //     public void clear() {
    //         // TODO Auto-generated method stub
    //         throw new UnsupportedOperationException("Unimplemented method 'clear'");
    //     }

    //     @Override
    //     public boolean containsKey(Object arg0) {
    //         // TODO Auto-generated method stub
    //         throw new UnsupportedOperationException("Unimplemented method 'containsKey'");
    //     }

    //     @Override
    //     public boolean containsValue(Object arg0) {
    //         // TODO Auto-generated method stub
    //         throw new UnsupportedOperationException("Unimplemented method 'containsValue'");
    //     }

    //     @Override
    //     public Integer get(Object arg0) {
    //         // TODO Auto-generated method stub
    //         throw new UnsupportedOperationException("Unimplemented method 'get'");
    //     }

    //     @Override
    //     public boolean isEmpty() {
    //         // TODO Auto-generated method stub
    //         throw new UnsupportedOperationException("Unimplemented method 'isEmpty'");
    //     }

    //     @Override
    //     public Integer put(String arg0, Integer arg1) {
    //         // TODO Auto-generated method stub
    //         throw new UnsupportedOperationException("Unimplemented method 'put'");
    //     }

    //     @Override
    //     public void putAll(Map<? extends String, ? extends Integer> arg0) {
    //         // TODO Auto-generated method stub
    //         throw new UnsupportedOperationException("Unimplemented method 'putAll'");
    //     }

    //     @Override
    //     public Integer remove(Object arg0) {
    //         // TODO Auto-generated method stub
    //         throw new UnsupportedOperationException("Unimplemented method 'remove'");
    //     }

    //     @Override
    //     public int size() {
    //         // TODO Auto-generated method stub
    //         throw new UnsupportedOperationException("Unimplemented method 'size'");
    //     }

    //     @Override
    //     public Comparator<? super String> comparator() {
    //         // TODO Auto-generated method stub
    //         throw new UnsupportedOperationException("Unimplemented method 'comparator'");
    //     }

    //     @Override
    //     public Set<Entry<String, Integer>> entrySet() {
    //         // TODO Auto-generated method stub
    //         throw new UnsupportedOperationException("Unimplemented method 'entrySet'");
    //     }

    //     @Override
    //     public String firstKey() {
    //         // TODO Auto-generated method stub
    //         throw new UnsupportedOperationException("Unimplemented method 'firstKey'");
    //     }

    //     @Override
    //     public SortedMap<String, Integer> headMap(String arg0) {
    //         // TODO Auto-generated method stub
    //         throw new UnsupportedOperationException("Unimplemented method 'headMap'");
    //     }

    //     @Override
    //     public Set<String> keySet() {
    //         // TODO Auto-generated method stub
    //         throw new UnsupportedOperationException("Unimplemented method 'keySet'");
    //     }

    //     @Override
    //     public String lastKey() {
    //         // TODO Auto-generated method stub
    //         throw new UnsupportedOperationException("Unimplemented method 'lastKey'");
    //     }

    //     @Override
    //     public SortedMap<String, Integer> subMap(String arg0, String arg1) {
    //         // TODO Auto-generated method stub
    //         throw new UnsupportedOperationException("Unimplemented method 'subMap'");
    //     }

    //     @Override
    //     public SortedMap<String, Integer> tailMap(String arg0) {
    //         // TODO Auto-generated method stub
    //         throw new UnsupportedOperationException("Unimplemented method 'tailMap'");
    //     }

    //     @Override
    //     public Collection<Integer> values() {
    //         // TODO Auto-generated method stub
    //         throw new UnsupportedOperationException("Unimplemented method 'values'");
    //     }
        
    // };
    public static void main(String[] args) {
        
        SortedMap<String , Integer> map = new TreeMap<>();
        map.put("vivek", 91);
        map.put("mohit", 89);
        map.put("yash", 93);
        map.put("Ayushman", 90);
        // the map will get sorted on the basis of alphabet 
        // if we keep interger before it will be sorted in accednding order 
        System.out.println(map);
        

        SortedMap< Integer , String> map1 = new TreeMap<>();
        map1.put(91 , "vivek");
        map1.put(89, "mohit");
        map1.put(93, "yash");
        map1.put( 90 ,"Ayushman");

        System.out.println(map1);


        System.out.println(map1.firstKey());
        System.out.println(map1.lastKey());
        System.out.println(map1.headMap(91));  // head se start ho kr 91 tak 
        System.out.println(map1.tailMap(91));
        // for using the above method the key should be integer
    }
    
}
