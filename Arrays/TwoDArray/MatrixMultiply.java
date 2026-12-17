package Arrays.TwoDArray;

public class MatrixMultiply 
{
    static int[][] getMatrixMultiplication(int[][] A,int[][] B)
    {
        if(A == null && B == null)
        {
            return null;
        }
        if(A != null && B == null)
        {
            return A;
        }
        if(A == null && B != null)
        {
            return B;
        }
        int[][] result = new int[A.length][A[0].length];
        for(int i = 0; i < A.length; i++)
        {
            for(int j = 0 ; j < B[0].length; j++)
            {
                for(int k = 0; k < A[0].length; k++)
                {
                    result[i][j] +=  A[i][k] * B[k][j];
                }
            }
        }
        return result;
    }
    public static void main(String[] args)
    {
        int [][] A = {
            {3,5,9},
            {7,6,2},
            {4,8,1}
        };

        int [][] B = {
            {1},
            {0},
            {0}
        };

        int [][] result = getMatrixMultiplication(A,B);

        for(int[] x : result)
        {
            for(int y : x)
            {
                System.out.print(y + " ");
            }
            System.out.println();
        }
    }
    
}
