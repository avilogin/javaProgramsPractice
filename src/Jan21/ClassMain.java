package src.Jan21;

public class ClassMain {

    public static void main(String[] args) {
        child1 c1 = new child1();
        c1.child1();
        c1.parent();
        System.out.println("---------------");

        child2 c2 = new child2();
        c2.child2();
        c2.child1();
        System.out.println("---------------");

        child3 c3 = new child3();
        c3.child3();
        c3.parent();
        c3.inter();
        System.out.println("---------------");
    }
}
