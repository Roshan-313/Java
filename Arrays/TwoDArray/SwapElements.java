package Arrays.TwoDArray;

public class SwapElements 
{
    static int[][] swapMatrix(int[][] A)
    {
        for(int i = 0; i < A.length; i++)
        {
            int left = 0;
            int right = A[0].length-1;
            while (left < right) 
            {
                int temp = A[i][left];
                A[i][left] = A[i][right];
                A[i][right] = temp;
                left++;
                right--;
            }
        }
        return A;
    }
    public static void main(String[] args)
    {
        int[][] A = {
            {3,5,9},
            {7,6,2},
            {4,8,1}
        };

        int[][] result = swapMatrix(A);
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
