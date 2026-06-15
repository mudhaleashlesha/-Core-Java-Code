package polymorphism.java;

class BaseParent
{
    void show()
    {
        System.out.println("Parent Class...");
    }
}
public class SubBase extends BaseParent{
    void show()
    {
        System.out.println("Sub base class...");
    }

    public static void main(String[] args) {
        BaseParent b=new BaseParent();
        b.show();
        b=new SubBase();
        b.show();
    }

}
