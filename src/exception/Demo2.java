package exception;

public class Demo2 {
    public static void main(String[] args) {
        try
        {
            int a=20/0;
            System.out.println(a);
        }
        catch (NullPointerException e)
        {
            System.out.println(e);
        }
        catch (ArithmeticException e)
        {
            System.out.println(e);
        }
    }
}
