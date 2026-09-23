public class Method2
{
    static void salary()
    {
        tax();
        System.out.println("Final Salary :");
    }
    static void tax()
    {
        DA();
        System.out.println("Tax Done");
    }
    static  void DA()
    {
        HRA();
        System.out.println("DA Done");
    }
    static void HRA()
    {
        BasicSalary();
        System.out.println("HRA Done");
    }
    static void BasicSalary()
    {
        
        System.out.println("Basic Calculated");
    }
    public static void main(String[] args)
    {
        salary();
    }
    
}
