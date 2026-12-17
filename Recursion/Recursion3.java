package Recursion;

public class Recursion3 
{
    static  void print(int i)
    {
        // if(i > 5)
        // {
        //     return ;
        // }

        // System.out.println(i);
        // print(i+1);

        if(i >=1)
        {
            System.out.println(i);
            print(i-1);
        }

        // int sum = 0;
        // if(i > 0)
        // {
        //     sum = sum + i;
        //     print(i-1);

        // }
        // System.out.println(sum);


    }
    public static void main(String[] args)
    {
        print(10);
    }
    
}
