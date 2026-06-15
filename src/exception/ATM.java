package exception;
//insufficient balance
class InsufficientBalanceException extends Exception
{
    public InsufficientBalanceException(String msg)
    {
        super(msg);
    }
}
 //Invalid pin
class InvalidPinException extends Exception
 {
     public InvalidPinException (String msg)
     {
         super(msg);
     }
 }

 //Network error
class NetworkFaliureException extends Exception
 {
     public NetworkFaliureException(String msg)
     {
         super(msg) ;
     }
 }

 //ATM logic
class ATMLogic
 {
     private final int correctPin=12345;
     private final double aBalance=3000;
     private final boolean networkConn=true;

     public void withdrawMoney(int pin, double amount) throws InvalidPinException,InsufficientBalanceException,NetworkFaliureException
     {
         //check entered pin is correct
         if(pin != correctPin)
         {
             throw new InvalidPinException("Invalid pin");
         }
         //check for network error
          if (!networkConn)
          {
              throw new NetworkFaliureException("Network connection is failed");
          }
         //check account balance is sufficient or not
         if(amount >= aBalance)
         {
             throw new InsufficientBalanceException("Insfficient balance");
         }

         // if no exception is thrown ,then withdraw process
         System.out.println("Success:"+aBalance+"dispensed successfully");
     }
 }


public class ATM {
    public static void main(String[] args) {
        ATMLogic a=new ATMLogic();
        int userPin=12345;
        double userAmount=5000;

        System.out.println("--------ATM--------");
        System.out.println("Requested Amount:"+userAmount+"\n");
         try
         {
             a.withdrawMoney(userPin,userAmount);

        }
         catch (InvalidPinException e)
         {
             System.out.println("XXX..Exception Triggered.. XXX\n"+e.getMessage());

         }
         catch (InsufficientBalanceException e)
         {
             System.out.println("XXX..Exception Triggered.. XXX\n"+e.getMessage());
         }
         catch (NetworkFaliureException e)
         {
             System.out.println("XXX..Exception Triggered.. XXX\n"+e.getMessage());

         }
         finally {
             System.out.println("Action :Please collect ATM card ");
             System.out.println("Transaction ended.....");
         }
    }
}
