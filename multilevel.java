package DSA.INHERITANCE;
class personn
{
    private String name;
    private int reg_no;
    private long acc_no;
    personn(String name, int reg_no, long acc_no)
    {
        this.name=name;
        this.reg_no=reg_no;
        this.acc_no=acc_no;
    }
    void dispaly1()
    {
        System.out.println(name+reg_no+acc_no);
    }
}
class employ extends personn
{
    private double b_salary;
    employ(String name, int reg_no, long acc_no,double b_salary)
    {
        super(null, 0, 0);
        this.b_salary = b_salary;
    }

    double calculate()
    {
        double g_salary= b_salary+(75.0/100*b_salary)+(25.0/100*b_salary);
        return g_salary;
    }
    void dispaly2()
    {
        System.out.println(b_salary+calculate());
    }
}
class facualty extends employ
{
    //s=subject
    private String s1;
    private String s2;
    facualty(String name, int reg_no, long acc_no,double b_salary,String s1, String s2)
    {
        super(name,reg_no,acc_no,b_salary);
        this.s1=s1;
        this.s2=s2;
    }
    void dispaly3()
    {
        System.out.println(s1+s2);
    }
} 

public class multilevel
 {
    public static void main(String[] args)
     {
        facualty f1= new facualty("smith", 61,32343, 256.89,"math","icp");
        f1.dispaly1();
        f1.dispaly2();
        f1.dispaly3();
    }
    
}
