package src.Jan20;

public class childClass extends constOverriding
{
    childClass()
    {
        //super();//this will call the parent class constructor explicitly
        //Even if you don’t write super(), Java adds it implicitly as the first line
        //This is called constructor chaining.
        System.out.println("Child class constructor");

    }

    public static void main(String[] args) {
        childClass c =  new childClass();

    }
}
