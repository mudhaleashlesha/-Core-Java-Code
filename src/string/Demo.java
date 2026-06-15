package string;

public class Demo {
    public static void main(String[] args)
    {
        String demo="Code Crafter";
        System.out.println(demo.substring(3,7));
        System.out.println(demo.toUpperCase());
        System.out.println(demo.toLowerCase());
        String name=" abcd ";
        System.out.println(name.trim());
        System.out.println(name);
        System.out.println(demo.equals(name));
        String second=" Abcd ";
        System.out.println(name.equalsIgnoreCase(second));
        System.out.println(demo.contains("Code"));
        System.out.println(demo.replace('e','a'));
        System.out.println(demo.replace("Code","Codes"));
        System.out.println(demo+name);


    }
}
