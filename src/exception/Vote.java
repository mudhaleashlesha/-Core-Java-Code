package exception;

public class Vote {
    public static void main(String[] args) throws Exception{
        int age=18;
        if(age<=18)
        {
            throw new Exception("not valid for vote");
        }
        else
        {
            System.out.println("valid for vote");
        }
    }
}
