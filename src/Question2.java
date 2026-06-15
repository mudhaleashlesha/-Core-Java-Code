public class Question2
{
     public static void main(String[ ]args)
     {
         int a[]=new int[4];
         a[0]=2;
         a[1]=5;
         a[2]=9;
         a[3]=6;
         int sum=0;
         for(int i=0;i<4;i++)
         {
             sum +=a[i];

         }
         System.out.println("Sum:"+sum);
     }
}