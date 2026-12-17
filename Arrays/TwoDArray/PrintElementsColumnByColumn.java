package Arrays.TwoDArray;

public class PrintElementsColumnByColumn 
{
    public static void main(String[] args)
    {
        int [][] A = {{1,2,3,4},{5,6,7},{8,9},{10}};
        for(int j = 0 ; j < A[0].length;j++)
        {
            for(int i = 0; i < A.length;i++)
            {
                if(j < A[i].length)
                {
                    System.out.print(A[i][j] + " ");
                }
            }
            System.out.println();
        }
    }
    
}
