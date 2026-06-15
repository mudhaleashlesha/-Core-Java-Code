package polymorphism.java;



public class Cal {
    int add(int a,int b)
    {
        return a+b;
    }
    int add(int a,int b,int c)
    {
        return a+b+c;
    }
    float add(float a,float b)
    {
        return a+b;
    }

    public static void main(String[] args) {
        Cal c=new Cal();
        System.out.println(c.add(32,3));
        System.out.println(c.add(2,3,4));
        System.out.println(c.add(3.2f,5.4f));
    }
}
