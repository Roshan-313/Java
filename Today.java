//Type Promotion:Automatic conversion of smaller data type 
//to larger data type by java before performing an operation 

//Golden rules:

//1) byte,short and char are always promoted to int
//bfr arthimetic operation

//2)if operands are of different types ,java promotes the smaller
//type to widest type int the experssion

//3)The result of the experssion is of that promoted type
public class Today 
{
    
    public static void main(String[] args)
    {
        // demo of byte and byte
        byte a = 10;
        byte b = 20;

        //byte c = a+b;//--->Error because lossy conversion
        //byte c = (byte)(a+b);
        int c = a+b;//Type Promotion
        System.out.println(c);

        //demo of byte and short
        byte d = 10;
        short s = 20;
        int z = d+s;
        System.out.println("byte + short = " + z);

        //byte f = d+s;--->Error ,Lossy Conversion
        int f = d+s;
        System.out.println(f);

        //demo short and short
        short s1 = 10;
        short s2 = 20;
        //short s3 = s1+s2;--->Error ,Lossy Conversion
        short s3 = (short) (s1+s2);
        
        System.out.println(s3);

        //char and char
        char c1 = 'A';
        char c2 = 'B';
        //char c3 = c1+c2;--->Error , lossy conversion
        char c3 = (char) (c1+c2);
         System.out.println(c3);


        //byte and char
        byte b1 = 30;
        char ch = 'R';
        //char cha = b1+ch;-->Error , lossy conversion
        char cha = (char) (b1+ch);
        System.out.println(ch);

        //short and char
        short sh = 20;
        char  cr = 'A';
        int v = sh+cr;
         System.out.println(v);


        //int and int
        int i1 = (int) Math.pow(2, 30);
        int i2 = (int) Math.pow(2, 25);
        int i3 = i1+i2;
        System.out.println(i3);

        //int and long
        int i4 = 2580;
        long l1 = 123456789;
        long l = i4+l1;
        System.out.println(l);



        //long and float
        long l2 = 636336247;
        float f6 =  25.652f;
        long l4 = (long) (l2+f6);
        System.out.println(l4);



        //float and double
        float f5 = 256.876f;
        double d1 = 625.625;
        double d2 = f5+d1;
        System.out.println(d2);

       //char and int 
       char ch1 = 'R';
       int i5 = 5;
       char ch2 = (char) (ch1+i5);
       System.out.println(ch2);

       //no type cast only do promotion


    }
    
}
