package DSA.INHERITANCE;
class pperson
{
    private String name;
    private int age;
    private long m_no;

    pperson(String name, int age, long m_no)
    {
        this.name=name;
        this.age=age;
        this.m_no=m_no;
    }
    void dispaly1()
    {
        System.out.println(name+" "+age+" "+m_no);
    }
}
class account extends pperson
{
    private String n_bank;
    private long acc_no;
    private double balace;

    account(String name, int age, long m_no,String n_bank, long acc_no)
    {
        super(name, age, m_no);
        this.n_bank=n_bank;
        this.acc_no=acc_no;
    }
    void deposite(double amount)
    {
        balace+=amount;
    }
    void withdrawl(double amount)
    {
        if(amount<balace)
        {
            System.out.println("NOT ENOUGH BALANCE");
        }
        else{
            balace-=amount;
        }
    }
    void dispaly2()
    {
        System.out.println(n_bank+acc_no+balace);
    }
}
public class haerical
 {
    public static void main(String[] args)
     {
        account a1= new account("Smith",18,9987654321l,"sbi:", 2305674878378378l);
        a1.deposite(10000);
        a1.withdrawl(3000);
        a1.dispaly1();
        a1.dispaly2();   
    } 
}
