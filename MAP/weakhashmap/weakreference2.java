package MAP.weakhashmap;

import java.lang.ref.WeakReference;

public class weakreference2 {
    public static void main(String[] args) {
        WeakReference<Phone> phoneweakreference = new WeakReference<>(new Phone("apple", " 16 pro max"));
        System.out.println(phoneweakreference.get());

        try {
            Thread.sleep(10000);
        }catch (Exception ignored) {
        }
        System.out.println(phoneweakreference);
    }
// dont normally use weak reference even if we use it we use it in cashing 
}

 class Phone {
    String brand;
    String model;

    public Phone(String brand , String model) {
        this.brand = brand;
        this.model= model;
    }

    @Override 
    public String toString() {
        return "Phone {" + "brand" + brand + "  model" + model +"}" ;
    
    }
}

// ALL THE ABOVE THING IS A PART OF GARBAGE COLLECTION 