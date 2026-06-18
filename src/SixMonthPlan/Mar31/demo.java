package src.SixMonthPlan.Mar31;

public class demo
{
    public static void main(String[] args) {

        System.out.println("Parent Reference child object");
        car c =  new ford();
        c.driver();
        c.music();

        System.out.println("Child Reference child object");
        ford f =  new ford();
        f.driver();
        f.music();
        
    }
}
