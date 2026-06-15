package Interface;
interface Circle
{
    void area(float r);
}
interface Triangle
{
    void areaT(int a);
}
public class Child implements Circle,Triangle{
     public void area(float r)
    {
        System.out.println("Area of circle:"+(3.14*r*r));
    }
    public void areaT(int a)
    {
        System.out.println("Area of square:"+(a*4));

    }

    public static void main(String[] args) {
        Child c=new Child();
        c.area(2f);
        c.areaT(20);
    }
}
