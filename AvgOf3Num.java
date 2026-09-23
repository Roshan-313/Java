import java.util.Scanner;

public class AvgOf3Num 
{
     //average of 3 numbers
    static void average(int x, int y, int z)
    {
        sum(x,y,z);
    }
    static void sum(int a,int b,int c)
    {
        int average;
        int sum = a+b+c;
        average = sum/3;
        System.out.println("The Average of 3 numbers is :" +average);
    }
    
    
    public static void main(String[] args) {

        Scanner scn = new Scanner(System.in);
        System.out.print("Enter 3 number :");
        int n1= scn.nextInt();
        int n2 = scn.nextInt();
        int n3 = scn.nextInt();
        average(n1,n2,n3);
    scn.close();
}
}
