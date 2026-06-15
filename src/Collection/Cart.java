package Collection;

import java.util.ArrayList;

public class Cart {

    String productName;
    int price;

    Cart(String productName,int price)
    {
        this.productName=productName;
        this.price=price;
    }

    public static void main(String[] args) {
        Cart c1=new Cart("mobile",14000);
        Cart c2=new Cart("laptop",45000);
        Cart c3=new Cart("headphone",800);
        Cart c4=new Cart("SmartBord",90000);
        ArrayList<Cart> a=new ArrayList<>();
        //Add products
        a.add(c1);
        a.add(c2);
        a.add(c3);
        a.add(c4);
        //view items
        System.out.println("Online Shopping Cart ");
        System.out.println("\nCart items.....");
        for (Cart i:a)
        {
            System.out.println("Product Name:"+i.productName+"  Price:"+i.price);

        }
        //update name
        System.out.println("\nUpdating name....");
        for (Cart i:a)
        {

              if(i.price==45000)
              {
                  i.productName="Table";
                  break;
              }
        }
        for (Cart i:a)
        {
            System.out.println("Product Name:"+i.productName+"Price:"+i.price);

        }
        System.out.println("Name Updated...");

        System.out.println("\nRemoving products...");
        a.remove(1);
        System.out.println("After removing..");
        for (Cart i:a)
        {
            System.out.println("Product Name:"+i.productName+"  Price:"+i.price);

        }
    }
}
