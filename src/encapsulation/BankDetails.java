package encapsulation;

class Bank
{
    private String bankName;
    private String location;
    private double loanOfIntrest;

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setLoanOfIntrest(double loanOfIntrest) {
        this.loanOfIntrest = loanOfIntrest;
    }

    public String getBankName() {
        return bankName;
    }

    public String getLocation() {
        return location;
    }

    public double getLoanOfIntrest() {
        return loanOfIntrest;
    }
}

public class BankDetails extends Bank {
    BankDetails(String bankName,String location , double loanOfIntrest)
    {
        super.setBankName(bankName);
        super.setLocation(location);
        super.setLoanOfIntrest(loanOfIntrest);
        this.show();
    }
    void show()
    {
        System.out.println("Bank Name:"+super.getBankName());
        System.out.println("Bank Location:"+super.getLocation());
        System.out.println("Loan of Intrest:"+super.getLoanOfIntrest());
    }

    public static void main(String[] args) {
        System.out.println("-------------------------------------------");
        BankDetails b1=new BankDetails("HDFC","Hupari",100000.30);
        System.out.println("-------------------------------------------");
        BankDetails b2=new BankDetails("BOI","Kolhapur",200000.30);
        System.out.println("------------------------------------------");
        BankDetails b3=new BankDetails("BOM","Pune",300000.30);
        System.out.println("-------------------------------------------");

    }
}
