package src.Jan21;

class student
{
    private int roll;
    private String name;
    private double marks;

    public void setRoll(int roll)
    {
        this.roll=roll;
    }

    public void setName(String name)
    {
        this.name=name;
    }

    public void setMarks(double marks)
    {
        if(marks>0 && marks<100)
        {
            this.marks= marks;
        }
    }

    public int getRoll()
    {
        return roll;
    }

    public String getName()
    {
        return name;
    }

    public double getMarks()
    {
        return marks;
    }
}

public class EncapsulationDemo {
    public static void main(String[] args) {
        student s1 = new student();

        s1.setRoll(23);
        s1.setName("Avijeet");
        s1.setMarks(78.59);

        System.out.println("Roll number is:"+s1.getRoll());
        System.out.println("Name is:"+s1.getName());
        System.out.println("Marks is :"+s1.getMarks());
    }
}
