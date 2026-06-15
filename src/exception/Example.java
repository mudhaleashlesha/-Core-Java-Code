package exception;

public class Example {
    public static void main(String[] args) {
        try
        {
            int arr[]={1,2,4,5,6,3,0};
            System.out.println(arr[8]);
        }
        catch (ArrayIndexOutOfBoundsException e)
        {
            System.out.println(e);
        }
    }
}
