import java.util.Scanner;

public class LargestCallMax 
{
    //largest() calls max() 
    static void largest(int x , int y , int z)
    {
        max(x,y,z);
    }
    static void max(int a , int b , int c)
    {
        if( a > b && a > c)
            System.out.println(a);
        else if( b > a && b > c)
            System.out.println(b);
        else
            System.out.println(c);
    }
    
    public static void main(String[] args) {

        Scanner scn = new Scanner(System.in);
        System.out.print("Enter 3 number : ");
        int n1 = scn.nextInt();
        int n2 = scn.nextInt();
        int n3 = scn.nextInt();
        largest(n1,n2,n3);
        scn.close();
    } 
}
