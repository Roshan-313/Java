package Arrays.TwoDArray;

public class MinElement 
{
    static int getMinElement(int[][] A)
    {
        int Min = A[0][0];
        for(int i = 0; i < A.length; i++)
        {
            for(int j = 0; j < A[i].length; j++)
            {
                if(A[i][j] < Min)
                {
                    Min = A[i][j];
                }
            }
        }
        return Min;
    }
    public static void main(String[] args)
    {
        int[][] A = {
            {3,5,9},
            {7,6,2},
            {4,8,1}
        };

        int result = getMinElement(A);
        System.out.println(result);
    }
    
}
