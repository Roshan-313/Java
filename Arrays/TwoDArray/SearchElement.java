package Arrays.TwoDArray;

public class SearchElement 
{
    static boolean searchElement(int[][] A,int key)
    {
        for(int i = 0; i < A.length; i++)
        {
            for(int j = 0; j < A[i].length; j++)
            {
                if(A[i][j] == key)
                {
                    return true;
                }
            }
        }

        return false;

    }
    public static void main(String[] args)
    {
        int[][] A = {
            {3,5,9},
            {7,6,2},
            {4,8,1}
        };
        int key = 10;

        boolean result = searchElement(A,key);
        if(result == true)
        {
            System.out.println("Key is found");
        }
        else
        {
            System.out.println("key is not found");
        }

    }
    
}
