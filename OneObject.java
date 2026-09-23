public class OneObject 
{
    void greet()
    {
        System.out.println("Hi");
    }

    // 2. Arguments, No return
    void printSum(int a, int b)
    {
        System.out.println("sum = " + (a + b));
    }

    // 3. No arguments, Return
    int getnumber()
    {
        return 100;
    }

    // 4. Arguments and Return
    int max(int x, int y)
    {
        if(x > y)
            return x;
        else
            return y;
    }

    public static void main(String[] args)
    {
        OneObject obj = new OneObject();
        obj.greet();
        obj.printSum(10,20);
        int num = obj.getnumber();
        System.out.println(num);

        int maximum = obj.max(10,20);
        System.out.println(maximum);
        
    }
    
}
