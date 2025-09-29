package DSA. INHERITANCE;

class personnn
{
    private String name;
    private int reg_no;
    private int age;

    void setdata1(String name, int reg_no, int age)
    {
        this.name=name;
        this.reg_no=reg_no;
        this.age=age;
    }

    void dispaly1()
    {
        System.out.println("name of the student:"+name+"\n"+ "the restration no.:"+reg_no+"\n"+"the age is:"+age);
    }
}
class student extends personnn
{
    private int m1;
    private int m2;
    void setdata2(int m1, int m2)
    {
       this.m1=m1;
       this.m2=m2;
    }
    int calculate()
    {
        return m1+m2;
    }
    void dispaly2()
{
    System.out.println("mark obtain:"+calculate());
}
}

public class basic
 {
    public static void main(String[] args) 
    {
        student s1= new student();
        s1.setdata1("smith", 235678, 34);
        s1.setdata2(20, 40);
        s1.dispaly1();
        s1.dispaly2();
    }
}