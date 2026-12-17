package Arrays.TwoDArray;

public class CountElementsInArray 
{
    public static void main(String[] args)
    {
        int [][] A = {{1,2,3,4},{5,6,7,11},{8,9,12,13,15}};
        int count = 0;
        for(int i = 0; i < A.length;i++)
        {
            for(int j = 0; j < A[i].length; j++)
            {
                count++;
            }
        }
        System.out.println(count);
    }
    
}
