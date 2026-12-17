package Arrays;

public class EvenDigitCount 
{
    static int getEvenDigitCount(int[] arr)
    {
        int count = 0;
        int num = 0;
        if(arr == null )
        {
            return 0;
        }
        for(int i = 0; i < arr.length; i++)
        {
            int digits = 0;
            num = arr[i];
            while(num > 0  || num < 0)
            {
                num = num / 10;
                digits++;
            }
            if(digits % 2 == 0)
            {
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args)
    {
        int [] arr = {12,345,-25,6,7896};
        System.out.println(getEvenDigitCount(arr));
    }
    
}
