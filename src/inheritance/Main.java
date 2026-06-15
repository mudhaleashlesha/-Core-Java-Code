package inheritance;
class SuperParent{
    void show()
    {
        System.out.println("Super Class");
    }
}

class ParentClasss extends SuperParent
{
    void show1()
    {
        System.out.println("Parent Class");
    }
}

public class Main extends ParentClasss{
    public static void main(String[] args) {
        Main m=new Main();
        m.show();
        m.show1();
    }
}
