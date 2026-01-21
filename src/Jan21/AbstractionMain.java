package src.Jan21;

public class AbstractionMain {
    public static void main(String[] args) {
        car c = new car();
        c.start(); // calls concrete method from abstract class
        c.fuelType();  // calls child implementation
        System.out.println("-----------------");

        truck t = new truck();
        t.start(); // calls concrete method from abstract class
        t.fuelType(); // calls child implementation
    }
}
