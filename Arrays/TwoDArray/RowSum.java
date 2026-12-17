package Arrays.TwoDArray;

public class RowSum 
{
    public static void main(String[] args)
    {
        int[][] A = {{1,2,3,4,},{5,6,7,8,9,10},{11,12,13,14,15}};
         
        for(int i = 0 ; i < A.length; i++)
        {
            int RowSum = 0;
            for(int j = 0 ; j < A[i].length ; j++)
            {
                RowSum = RowSum + A[i][j];
            }
            System.out.println("Row " + (i + 1) + " Sum " + " = " + RowSum);
        }
    }
    
}
