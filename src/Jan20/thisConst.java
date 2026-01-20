package src.Jan20;

public class thisConst {

    int roll;
    String name;
    String course;
    thisConst()
    {
        this(0,"Unknown","NA");
        System.out.println("Default Constructor");
    }
    thisConst(int roll, String name)
    {
        this(roll,name,"Java");

    }

    thisConst(int roll, String name, String course)
    {
        this.roll= roll;
        this.name=name;
        this.course=course;
    }

    void display()
    {
        System.out.println(roll+ " " +name+" " +course+" ");
    }
    public static void main(String[] args) {

        thisConst t1= new thisConst();//this is initializing the variables
        t1.display();

        thisConst t2 = new thisConst(22,"Avijeet");//this is calling the 2 arg constructor
        t2.display();

        thisConst t3 = new thisConst(55,"Rahul","Python");
        t3.display();


    }
}
