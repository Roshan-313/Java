public class Method1 
{
    // add
    //static void add(int x, int y)
    void add(int x, int y)
    {
        int a = x + y;
        System.out.println(a);
    }

    //square
    //staic void square(int x)
    void square(int x)
    {
        int  s = x*x;
        System.out.println(s);
    }

    //even or odd
    //static void evenorodd(int x)
    void evenorodd(int x)
    {
        if( x%2 == 0)
            System.out.println("Even");
        else
            System.out.println("Odd");
    }

    //max
    //static void max(int x, int y, int z)
    void max(int x, int y, int z)
    {
        if(x > y && x > z)
            System.out.println(x);
        else if(y > x && y > z)
            System.out.println(y);
        else 
            System.out.println(z);
    }
     
    //static void countdigit(int n)
    void countdigit(int n)
    {
        int count = 0;
        while(n > 0)
        {
    
            //int digit = n % 10;
            n = n / 10;
             count++;
        }
        System.out.println(count);
    }

    //static void palindrome(int p)
    void palindrome(int p)
    {
        int reverse = 0;
        int temp = 0;
        temp = p;
        while(p > 0)
        {
            int digit = p % 10;
            reverse = reverse * 10 +  digit;
            p = p / 10;
            //temp = reverse;
        }
        if(temp == reverse  )
                System.out.println("Palindrome");
            else
                System.out.println("Not a Palindrome");
    }
            
    public static void main(String[] args)
    {
        Method1 obj = new Method1();

        //Method1.add(10, 20);
        obj.add(10,20);

        //Method1.square(2);
        obj.square(2);

        //Method1.evenorodd(3);
        obj.evenorodd(12);

        //Method1.max(10,21,3);
        obj.max(1,25,18);

        //Method1.countdigit(6363364);
        obj.countdigit(7649338);

        //Method1.palindrome(1221);
        //obj.palindrome(112233);
        obj.palindrome(12321);



    }
}