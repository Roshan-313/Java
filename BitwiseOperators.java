//Bitwise operators 
public class BitwiseOperators 
{
    public static void main(String[] args)
    {
        int x = 10;
        int y = 6;
        int z;

        System.out.println("And :" +(x & y));
        System.out.println("OR :"  +(x | y));
        System.out.println("XOR :"  +(x ^ y));
        System.out.println("NOT :"  +(~x));
        System.out.println("NOT :" +(~y));

        System.out.println("Left Shift");
        int a = 10;
        System.out.println("shift by 1 : " +(a << 1));
        System.out.println("shift by 2 places :" +(a << 2));
        System.out.println("shift by 3 places :" +(a << 3));

        System.out.println("Right Shift");//assign right shift
        int  b = 80;
        System.out.println("shift by 1 :" +(b >> 1));
        System.out.println("shift by 2 places :"  +(b >> 2));
        System.out.println("shift by 3 places :" +(b >> 3));

        System.out.println("Unsigned Right Shift");
        int c = 10;
        System.out.println("shift by 1 : " +(c >> 1));
        System.out.println("shift by 2 places :" +(c >> 2));
        System.out.println("shift by 3 places :" +(c >> 3));




    }
    
}
