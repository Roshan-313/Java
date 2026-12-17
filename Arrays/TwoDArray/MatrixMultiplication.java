package Arrays.TwoDArray;

public class MatrixMultiplication 
{
    public static void main(String[] args)
    {
        int[][] A = {{1,2},{3,4},{5,6}};
        int[][] B = {{5,6,9},{7,8,10}};

        int [][] C = new int[A.length][B[0].length];
        for(int i = 0; i < A.length; i++)
        {
            for(int j = 0 ; j < B[0].length; j++)
            {
                for(int k = 0; k < B.length ; k++)
                {
                    C[i][j] = C[i][j] + (A[i][k] * B[k][j]);
                    //A[i][k] → Selects an element from the current row of A.
                    // B[k][j] → Selects an element from the current column of B.
                }
                System.out.print(C[i][j] + " ");
            }
            System.out.println();
        }
    }
    
}
