package keywords;
//using 'this' keyword we can access current class instance var,methode,constructor
public class Demo {
    String name;
    int age;
    Demo()
    {
        this("Abcd",20);
    }
    Demo(String n,int a)
    {
        //use of this keywords
        this.name=n;
        this.age=a;
        this.show();
    }
    void show()
    {
        System.out.println("Name:"+this.name+"  Age:"+this.age);
    }

    public static void main(String[] args) {
        Demo d=new Demo();

    }
}
