package Abstract;


abstract class Bank
{

    void show()
    {
        System.out.println("Abstract Data");
    }
}

public class RBL extends Bank {
    void show()
    {
        System.out.println("Data Display");
    }
    public static void main(String[] args)
    {
        RBL r=new RBL();
        r.show();
    }

}

