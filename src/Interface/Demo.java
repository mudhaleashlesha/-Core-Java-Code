package Interface;
interface A
{
    void show();
}
public class Demo implements A{
    public void show()
    {
        System.out.println("Show method");
    }

    public static void main(String[] args) {
        Demo d=new Demo();
        d.show();
    }
}