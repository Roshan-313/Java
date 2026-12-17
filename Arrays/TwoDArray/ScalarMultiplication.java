package Arrays.TwoDArray;

public class ScalarMultiplication 
{
    static int [][] scalarMultiplication(int [][] A, int Scalar)
    {
        int [][] C = new int[A.length][A[0].length];
        for(int i = 0; i < A.length; i++)
        {
            for(int j = 0 ; j < A[0].length; j++)
            {
                C[i][j] = A[i][j] * Scalar;
            }
        }
        return C;
    }
    public static void main(String[] args)
    {
        int[][] A = {
            {3,5,9},
            {7,6,2},
            {4,8,1}
        };

        int Scalar = 2;
        int[][]  result = scalarMultiplication(A, Scalar); 
        for(int[] x : result)
        {
            for(int y : x)
            {
                System.out.print(y + "  ");
            }
            System.out.println();
        }
    }
    
}
