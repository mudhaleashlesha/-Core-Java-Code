package encapsulation;

class Parent
{
    private String name;
    private String username;
    private String password;

    public void setName(String name) {
        this.name = name;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}
public class Demo extends Parent{
     Demo()
     {
         super.setName("Code crafters");
         super.setUsername("Codecrafters@123");
         super.setPassword("12345");
         this.show();
     }
     void show()
     {
         System.out.println("Name:"+super.getName());
         System.out.println("UserName:"+super.getUsername());
         System.out.println("Password:"+super.getPassword());

     }

    public static void main(String[] args) {
        Demo d=new Demo();
    }
}
