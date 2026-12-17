package Arrays.TwoDArray;

public class SumOfAllElementsInArray 
{
    public static void main(String[] args)
    {
        int [][] A = {{1,2,3,4,},{5,6,7,8,9,10},{11,12,13,14,15}};
        int sum = 0;
        for(int i = 0; i < A.length;i++)
        {
            for(int j = 0; j < A[i].length;j++)
            {
                sum = sum + A[i][j];
            }
        }
        System.out.println(sum);
    }
    
}
