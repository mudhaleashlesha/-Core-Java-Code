package polymorphism.java;

public class Circle {
    int circle1(int r)
    {
        return r*2;
    }
    double circle1(float r)
    {
        return 3.14*r*r;
    }

    public static void main(String[] args) {
        Circle c=new Circle();
        System.out.println(c.circle1(4));
        System.out.println(c.circle1(4.3f));
    }
}
