package constructor;


public class Demo {

       /* public Demo()
        {
            System.out.println("Hello");
        }*/
   public  Demo(int a,int b)
   {
       System.out.println(a+b);
   }
    public static void main(String[] args) {
        Demo d=new Demo(4,6);
    }

}
