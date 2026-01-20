package src.Jan20;

public class constOverload {

    int id ;
    String name;

    constOverload()
    {
        System.out.println("Default Constructor");
    }

    constOverload(int empid, String empname)
    {
        id = empid;
        name = empname;
    }

    void print()
    {
        System.out.println(id +" " + name+" ");
    }
    public static void main(String[] args) {
        constOverload c =  new constOverload();// This will call the default constructor
        constOverload c1 =  new constOverload(11,"Avijeet");
        c1.print();


    }
}
