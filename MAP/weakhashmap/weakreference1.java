package MAP.weakhashmap;
// STORNG REFERENCE

public class weakreference1 {
    public static void main(String[] args) {
    Phone phone = new Phone("apple", "16 pro max"); // strong reference 
    System.out.println(phone);
    phone= null;
    System.out.println(phone);
    }
    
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
