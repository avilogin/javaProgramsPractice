package src.Jan21;

public class SuperChild extends SuperKeyword
{
    void childSuper()
    {
        super.parent();
        System.out.println("I am child class");
    }

    SuperChild()
    {
        System.out.println("I am a child constructor");
    }
}


