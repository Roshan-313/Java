package Arrays.TwoDArray;

public class SumOfElements {
    static int getSumOfElements(int[][] A)
    {
        int Sum = 0;

        for(int i = 0; i < A.length; i++)
        {
            for(int j = 0; j < A[i].length; j++)
            {
                Sum = Sum + A[i][j];
            }
        }
        return Sum;
    }
    public static void main(String[] args)
    {
        int[][] A = {
            {3,5,9},
            {7,6,2},
            {4,8,1}
        };
        int result = getSumOfElements(A);
        System.out.println(result);
    }
    
}
