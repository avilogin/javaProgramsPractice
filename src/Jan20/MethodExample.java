package src.Jan20;

public class MethodExample {
    int add(int a,int b)
    {
        return a+b;
    }

    void display()
    {
        System.out.println("Final Result");
    }

    public static void main(String[] args) {
        MethodExample m =  new MethodExample();
        int result = m.add(5,6);
        m.display();
        System.out.println(result);

    }
}
