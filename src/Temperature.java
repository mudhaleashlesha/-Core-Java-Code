import java.util.Scanner;
public class Temperature {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter temperature in Celsius:");
        float c=sc.nextFloat();

        System.out.println("Celsius Temperature:"+c);

        float f=(c*9/5)+32;
        System.out.println("Temperature in Fahrenheit:"+f);
      sc.close();
    }
}
