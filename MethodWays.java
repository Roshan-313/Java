public class MethodWays 
{
    // 1.no args, no returns
    static void greet()
    {
        System.out.println("Hi");
    }

    // 2.Args nut no return

    static void printSum(int a , int b)
    {
        System.out.println("sum = " + (a+b));
    }

    // 3.no args nut return
    static int getnumber()
    {
        return 100;
    }

    // 4.args and return

    static int max (int x , int y)
    {
        if(x > y)
            return x;
        else
            return y;
    }
    public static void main(String[ ]args)
    {
        greet();

        printSum(10,20);

        int num = getnumber();
        System.out.println(num);

        int n = max (10,20);
        System.out.println(n);


    }
    
    
}
