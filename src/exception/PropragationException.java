package exception;

public class PropragationException{
        void m()throws Exception
        {
            int a=10/0;
            System.out.println(a);
        }
        void n()throws Exception
        {
            m();
        }
        void o() throws Exception
        {
            n();
        }
    public static void main(String[] args) throws Exception {
           PropragationException p=new PropragationException();
           p.o();
    }
}
