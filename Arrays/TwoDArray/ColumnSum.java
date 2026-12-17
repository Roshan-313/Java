package Arrays.TwoDArray;

public class ColumnSum 
{
    public static void main(String[] args)
    {
        int[][] A = {{1,2,3,4,},{5,6,7,8,9,10},{11,12,13,14,15}};
    
        for(int j = 0; j < A[0].length; j++ )
        {
            int ColumnSum = 0;
            for(int i = 0 ; i < A.length;i++)
            {
                if(j < A[i].length)
                {
                    ColumnSum = ColumnSum + A[i][j];
                }
            }
            System.out.println("Column " + (j + 1) + " Sum" + " = " + ColumnSum);
        }
    }
    
}
