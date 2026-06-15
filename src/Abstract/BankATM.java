package Abstract;
abstract class ATM
{
    abstract void withdraw(double amt);
    abstract void checkBalance();
}
public class BankATM extends ATM {
    private double bal=10000;
    void withdraw(double amt)
    {
        if(amt<=bal)
        {
            bal-=amt;
            System.out.println("Withdraw :"+amt);
        }
        else
        {
            System.out.println("Insufficient balance.");
        }
    }
      void checkBalance()
      {
          System.out.println("Remaning Amount:"+bal);
      }

    public static void main(String[] args) {
           BankATM b=new BankATM();
           b.withdraw(2000);
           b.checkBalance();
    }
}
