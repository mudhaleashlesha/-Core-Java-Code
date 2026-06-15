package Interface;
interface Payment
{
    void pay(double amount);
}

class CreditCard implements Payment {
    public void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using Credit Card");
    }
}
class UPI implements Payment {
    public void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using UPI");
    }
}

class DebitCard implements Payment {
    public void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using Debit Card");
    }
}
public class PaySystem {
    public static void main(String[] args) {

        double amount = 1500;
        CreditCard c=new CreditCard();
        UPI u=new UPI();
        DebitCard d=new DebitCard();

        c.pay(amount);
        u.pay(amount);
        d.pay(amount);
    }
}

