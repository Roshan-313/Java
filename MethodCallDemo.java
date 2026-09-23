public class MethodCallDemo 
{
    static void A()
    {
        B();
    }
    static void B()
    {
        C();
    }
    static void C()
    {
        System.out.println("HELLO");
    }
    public static void main(String[] args)
    {
        A();

    }
    
}
