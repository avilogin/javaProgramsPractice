package src.Jan21;

public class RunPolymain
{
    public static void main(String[] args) {

        // Case 1: Child class reference and child class object
        RunPoly2 r = new RunPoly2();
        r.print();   // Calls RunPoly2's print()
        System.out.println("--------------");

        // Case 2: Parent class reference and parent class object
        RunPoly r1 = new RunPoly();
        r1.print();  // Calls RunPoly's print()
        System.out.println("------------------");

        // Case 3: Parent class reference and child class object (Runtime Polymorphism)
        RunPoly r2 = new RunPoly2();
        r2.print();  // Calls RunPoly2's print() due to method overriding
        System.out.println("----------------");



    }
}
