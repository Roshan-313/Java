import java.util.*;
public class ScannerDemo 
{
    public static void main (String[] args)
    {
        int a,b,c;
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter a first Number:");
        a = scn.nextInt();
        System.out.println("Enter a Second Number:");
        b = scn.nextInt();
        c = a+b;
        System.out.println("Result:" +c);

        //to calculate area of rectangle
        int l,b1,r;
        Scanner scn1 = new Scanner(System.in);
        System.out.println("Enter length:");
        l = scn1.nextInt();
        System.out.println("Enter breath:");
        b1 = scn1.nextInt();
        r = l*b1;
         System.out.println("Area of Rectangle:" +r);

        // to calculate area of triangle

        int h,b2,t;
        Scanner scn2 = new Scanner(System.in);
        System.out.println("Enter height:");
        h = scn2.nextInt();
        System.out.println("Enter breath:");
        b2 = scn2.nextInt();
        t = 1/2*h*b2;
        System.out.println("Area of Triangle:" +r);

        scn.close();
    }
}
