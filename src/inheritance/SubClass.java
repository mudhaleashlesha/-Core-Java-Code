package inheritance;

class Base{
    void dispaly()
    {
        System.out.println("Base class");
    }
}
class Child1 extends Base
{
    void show()
    {
        System.out.println("Child1 class");

    }
}
class Child2 extends Base
{
    void get()
    {
        System.out.println("Child2 class");

    }
}
public class SubClass {
    public static void main(String[] args) {
        Child1 c1=new Child1();
        c1.show();
        c1.dispaly();
        Child2 c2 =new Child2();
        c2.get();
        c2.dispaly();
    }
}
