package Arrays.TwoDArray;

public class PrintBoundaryElements 
{
    static void printBoundaryElements(int[][] A)
    {
        if(A == null)
        {
            return;
        }

        for(int i = 0; i < A.length; i++)
        {
            for(int j = 0; j < A[0].length; j++)
            {
                if(i > 0 && i < A.length-1 && j > 0 && j < A.length-1)
                {
                    System.out.print("  ");
                }
                else
                {
                    System.out.print(A[i][j] + " ");
                }

            }
            System.out.println();
        }
    }
    public static void main(String[] args)
    {
        int[][] A = {
            {3,5,9},
            {7,6,2},
            {4,8,1}
        };

        printBoundaryElements(A);
    }
    
}
