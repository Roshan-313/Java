package Arrays;
public class TwoDimensionalArrayDemo
{
    public static void main(String[] args)
    {
        int[][] A = {{1,2,3},{4,5,6},{7,8,9}};
        int[][] B = {{1,0,0},{0,1,0},{0,0,1}};

        //print 2D Array

        // for(int i = 0; i < A.length; i++)
        // {
        //     for(int j = 0; j < A[i].length; j++)
        //     {
        //         System.out.print(A[i][j] + " ");
        //     }
        //     System.out.println();
        // }

        //Adding Two 2D Array
        int[][] C = new int[A.length][B.length];
        for(int i = 0; i < A.length; i++)
        {
            for(int j = 0; j < B.length; j++)
            {
                C[i][j] = A[i][j] + B[i][j];
                System.out.print(C[i][j]+ " ");
            }
            System.out.println();
        }

        //Using for each
        // for(int[] x : A)// Passing Reference
        // {
        //     for(int y : x)//Fecthing Elements 
        //     {
        //         System.out.print(y + " ");
        //     }
        //     System.out.println();
        // }

    }
    
}