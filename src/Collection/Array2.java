package Collection;

import java.util.ArrayList;

public class Array2 {

        int id;
        String name;
        Array2(int id,String name)
        {  this.id=id;
           this.name=name;
        }

    public static void main(String[] args) {
        Array2 a=new Array2(20,"jay");
        Array2 a1=new Array2(21,"siya");
        Array2 a2=new Array2(22,"ram");
        Array2 a3=new Array2(21,null);
       ArrayList<Array2> al=new ArrayList<>();
        al.add(a);
        al.add(a1);
        al.add(a2);
        al.add(a3);
        al.remove(2); // remove value
        for(Array2 i:al) {
            System.out.println("Id:"+i.id+ "  Name:" +i.name);
        }
    }

}
