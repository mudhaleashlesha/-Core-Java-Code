package keywords;
//use super word in first line of method ,cons....
class BaseSuper
{
    int a=21;
    BaseSuper(int number)
    {
        System.out.println("Parent class constructor called..."+number);
    }
    int calculateSquare(int number)
    {
        return number*number;
    }
}
public class SuperEx extends BaseSuper{
    int number;
    SuperEx(int n)
    {
        //parent class constructor calling
        super(n);

        //parent class method calling
        System.out.println("Parent class Method:"+super.calculateSquare(n));

        //parent class instance variable
        this.number=n;
        System.out.println("this is parent class var:"+super.a);
        System.out.println("this is current class var:"+this.number);

    }

    public static void main(String[] args) {

          SuperEx sp=new SuperEx(10);
    }

}
