package Arrays.TwoDArray;

public class MaxElement 
{
    static int getMaxElement(int[][] A)
    {
        int Max = A[0][0];
        for(int i = 0; i < A.length; i++)
        {
            for(int j = 0; j < A[i].length; j++)
            {
                if(A[i][j] > Max)
                {
                    Max = A[i][j];
                }
            }
        }
        return Max;
    }
    public static void main(String[] args)
    {
        int[][] A = {
            {3,5,9},
            {7,6,2},
            {4,8,1}
        };

        int result = getMaxElement(A);
        System.out.println(result);
    }
    
}
