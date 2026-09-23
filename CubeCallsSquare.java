import java.util.Scanner;

public class CubeCallsSquare 
{
      //cube calls square
    static void cube(int x)
    {
        square(x);
    }
    static void square(int y)
    {
        int square = y*y;
        int cube = square*y;
        System.out.println(cube);
    }
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter a number :");
        int n = scn.nextInt();
        cube(n);

        scn.close();
        
    }
    
}
