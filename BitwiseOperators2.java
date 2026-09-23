public class BitwiseOperators2 
{
     public static void main(String[] args) 
    {
        int x = 10;
        int y = 6;
        int z;

        System.out.println("AND:"+(x&y));
        System.out.println("OR:"+(x|y));
        System.out.println("XOR:"+(x^y));
        System.out.println("NOT:"+(~x));

        System.out.println("Left Shift:");
        int a = 10;
        System.out.println("Shift by 1 place: "+(a<<1));
        System.out.println("Shift by 2 place: "+(a<<2));
        System.out.println("Shift by 3 place: "+(a<<3));

        System.out.println("Right Shift:(Signed right shift)");
        int b = 50;
        System.out.println("Shift by 1 place: "+(b>>1));
        System.out.println("Shift by 2 place: "+(b>>2));
        System.out.println("Shift by 3 place: "+(b>>3));

        System.out.println("Right Shift:(Unisgned right shift)");
        int c = 30;
        System.out.println("Shift by 1 place: "+(c>>>1));
        System.out.println("Shift by 2 place: "+(c>>>2));
        System.out.println("Shift by 3 place: "+(c>>>3));

        //Relational Operators
        int m = 10, n = 20;
        System.out.println(m==n);
        System.out.println(m!=n);
        System.out.println(m>n);
        System.out.println(m>=n);
        System.out.println(m<n);
        System.out.println(m<=n);

        //Assignment Operators
        int p = 18;
        System.out.println("P = "+p);

        p+=5;//18+5=23
        System.out.println("P = "+p);

        p-=5;//23-5=18
        System.out.println("P = "+p);

        p*=2;//18*2=36
        System.out.println("P = "+p);

        p/=2;//36/2=18
        System.out.println("P = "+p);

        p%=4; //18%4 = 2
        System.out.println("P = "+p);

        //Logical operators
        int q = 18;
        boolean r = false;
        System.out.println(q>10 && q<20); //Logical AND(&&)
        System.out.println(q>18 || q>20); //Logical OR(||)
        System.out.println(!r); //Logical NOT


    }
    
}
