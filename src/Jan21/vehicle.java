package src.Jan21;

abstract class vehicle
{
    vehicle()//constructor
    {
        System.out.println("Vehicle Constructor called");
    }
     abstract void fuelType();//abstract method

    void start()
    {
        System.out.println("Both start same");
    }

}

class car extends vehicle
{
    @Override
    void fuelType() {
        System.out.println("Petrol");
    }
}

class truck extends vehicle
{
    void fuelType()
    {
        System.out.println("Diesel");
    }
}
