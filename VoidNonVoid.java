import java.util.*;
public class VoidNonVoid 
{
    //static void
    // static void checkevenodd(int num)
    // {
    //     if(num % 2 == 0)
    //     {
    //         System.out.println("Even");
    //     }
    //     else
    //     {
    //         System.out.println("Odd");
    //     }

    // }

    // static non-void
    // static boolean isEven(int num)
    // {
    //     return num % 2 == 0;
    // }

    // instance void 
    // void evenorodd(int num)
    // {
    //     if(num % 2 == 0)
    //     {
    //         System.out.println("Even");
    //     }
    //     else
    //     {
    //         System.out.println("odd");
    //     }
    // }

    // instance non-void
    boolean isEven(int n)
    {
        return n % 2 == 0;
    }

    //
    public static void main(String[] args)
    {
        //take input and call
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter a number :");
        int num = scn.nextInt();
        //checkevenodd(num);

        // boolean result = isEven(num);
        // System.out.println(result);

        VoidNonVoid obj = new VoidNonVoid();
        //obj.evenorodd(num);
        boolean result = obj.isEven(num);
        System.out.println(result);
        
        scn.close();
    }
    
}
