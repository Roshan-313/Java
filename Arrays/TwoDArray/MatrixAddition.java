package Arrays.TwoDArray;

public class MatrixAddition 
{
    public static void main(String[] args)
    {
        int[][] A = {
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12}
        };
        int[][] B = {
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12}
        };

        int[][] C = new int[A.length][A[0].length];
        for(int i = 0 ; i < A.length; i++)
        {
            for(int j = 0 ; j < A[i].length; j++)
            {
                C[i][j] = A[i][j] + B[i][j];
                System.out.print(C[i][j] + " ");
            }
            System.out.println();
        }
    }
    
}
