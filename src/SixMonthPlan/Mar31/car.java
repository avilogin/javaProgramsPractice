package src.SixMonthPlan.Mar31;

abstract public class car {

   public abstract void driver();

    public void music()
    {
        System.out.println("playing Music1");
    }
}

class ford extends car
{

    public void driver()
    {
        System.out.println("Car Driving");
    }

    public void music()
    {
        super.music();
        System.out.println("playing Music2");
    }
}


