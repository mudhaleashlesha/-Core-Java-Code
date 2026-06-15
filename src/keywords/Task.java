package keywords;
class Parent
{
    double pi=3.14;

    int diameter(int r)
    {
        return r*2;
    }
}
public class Task extends Parent{

    Task(int r)
    {
        System.out.println("Diameter:"+super.diameter(r));
        System.out.println("Area:"+super.pi*r*r);
    }

    public static void main(String[] args) {
        Task t=new Task(10);
    }
}
