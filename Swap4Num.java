public class Swap4Num 
{
    public static void main(String[] args)
    {
        // with using memeory
        /*int a = 10;
        int b = 20;
        int c = 30;
        int d = 40;
        int temp;

        System.out.println("Before Swapping:"); 
        System.out.println("a = " + a);
        System.out.println("b = " + b); 
        System.out.println("c = " + c);
        System.out.println("d = " + d);

        temp = d;
        d = c;
        c = b;
        b = a;
        a = temp;

        System.out.println("After Swapping:"); 
        System.out.println("a = " + a);
        System.out.println("b = " + b); 
        System.out.println("c = " + c);
        System.out.println("d = " + d);*/

        //with out using memory

        int a = 10;
        int b = 20;
        int c = 30;
        int d = 40;
        int temp;

        System.out.println("Before Swapping:"); 
        System.out.println("a = " + a);
        System.out.println("b = " + b); 
        System.out.println("c = " + c);
        System.out.println("d = " + d);

        a = a+b+c+d;
        b = a-b-c-d;
        c = a-b-c-d;
        d = a-b-c-d;
        a = a-b-c-d;

        System.out.println("After Swapping:"); 
        System.out.println("a = " + a);
        System.out.println("b = " + b); 
        System.out.println("c = " + c);
        System.out.println("d = " + d);
    }
    
}
