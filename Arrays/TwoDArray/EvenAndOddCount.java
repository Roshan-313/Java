package Arrays.TwoDArray;

import java.util.Arrays;

public class EvenAndOddCount 
{
    static int[] getEvenAndOddCount(int[][] A)
    {
        int EvenCount = 0;
        int OddCount = 0;
        
        for(int i = 0 ;i < A.length; i++)
        {
            for(int j = 0 ; j < A[i].length; j++)
            {
                if(A[i][j] % 2 == 0)
                {
                    EvenCount++;
                }
                else
                {
                    OddCount++;
                }
            }
        }
        return new int[] {EvenCount,OddCount};
    }
    public static void main(String[] args)
    {
        int[][] A = {
            {3,5,9},
            {7,6,2},
            {4,8,1}
        };

        int [] result = getEvenAndOddCount(A);
        System.out.println(Arrays.toString(result));
    }
    
}
