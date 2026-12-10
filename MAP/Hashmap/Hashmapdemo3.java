package MAP.Hashmap;

import java.util.HashMap;

public class Hashmapdemo3 {

    public static void main(String[] args) {

        HashMap<Person , String> map = new HashMap<>();

        Person p1 = new Person("alice",1);
        Person p2 = new Person("bob",2);
        Person p3 = new Person("alice",1);

        map.put(p1,"Engineer"); //hashcode1 --> index1
        map.put(p2,"Designer"); //hashcode2 --> index2
        map.put(p1,"Manager");  //hashcode3 --> index3

        System.out.println("hashmap size :" + map.size());
        System.out.println("Value for p1:" + map.get(p2));
        System.out.println(" :" + map.get(p3));

        }
        
    class Person {
        private String name;

        private int id ;


        public Person(String name, int id) {
            this.name = name;
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public int getId() {
            return id;
        }
    }
    // 45:00
}
