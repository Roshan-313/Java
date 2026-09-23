// with using memory
public class Swap3Num 
{
    public static void main(String[] args)
    {
        /*int a = 10;
        int b = 20;
        int c = 30;
        int temp;

        System.out.println("Before Swapping:"); 
        System.out.println("a = " + a);
        System.out.println("b = " + b); 
        System.out.println("c = " + c);


        temp = a;
        a = b;
        b = c;
        c = temp;

        System.out.println("After Swapping:"); 
        System.out.println("a = " + a);
        System.out.println("b = " + b); 
        System.out.println("c = " + c);*/

        //without usinng memory
        int a = 10;
        int b = 20;
        int c = 30;

        System.out.println("Before Swapping:"); 
        System.out.println("a = " + a);
        System.out.println("b = " + b); 
        System.out.println("c = " + c);

        a = a+b+c;//a=60
        c = a-b-c;//c=10
        b = a-b-c;//b=30
        a = a-b-c;//a=20

        System.out.println("After Swapping:"); 
        System.out.println("a = " + a);
        System.out.println("b = " + b); 
        System.out.println("c = " + c);



    }
    
}
