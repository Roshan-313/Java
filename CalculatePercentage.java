import java.util.Scanner;

public class CalculatePercentage 
{
    //calculate percentage
    static void percentage(int x, int y, int z,int r,int q)
    {
        total_marks(x,y,z,r,q);
    }
    static void total_marks(int a,int b,int c,int d,int e)
    {
        int average;
        int sum = a+b+c+d+e;
        average = sum/5;
        System.out.println("The percentage of 5 subject is : " +average +"%");
    }
    
    
    public static void main(String[] args) {

        Scanner scn = new Scanner(System.in);
        System.out.print("Enter 5 subject marks :");
        int n1= scn.nextInt();
        int n2 = scn.nextInt();
        int n3 = scn.nextInt();
        int n4 = scn.nextInt();
        int n5 = scn.nextInt();
        percentage(n1,n2,n3,n4,n5);
    scn.close();
}
}
