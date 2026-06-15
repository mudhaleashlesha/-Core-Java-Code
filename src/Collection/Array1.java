package Collection;

import java.util.ArrayList;

public class Array1 {
    public static void main(String[] args) {
        ArrayList<Integer> a=new ArrayList<>();
        a.add(101); //insert value
        a.add(102);
        a.add(103);
        a.add(null); //null value
        a.add(103);  //duplicate value
        a.set(1,20); //set value
        System.out.println(a);
        for(Integer i:a)
        {
            System.out.println(i);
        }
    }
}
