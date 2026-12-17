package Integer_Array_Practice_Q;

public class EvenDigitsCount 
{
    public int evenDigitsCount(int[] arr)
    {
        int num = 0;
        int count = 0;
        for(int i = 0; i < arr.length; i++)
        {
            int digits = 0;
            num = arr[i];
            while(num > 0)
            {
                num = num / 10;
                digits++;
            }
            if(digits % 2 == 0)
            {
                count++;
            }
            
        }
        return  count;
    }
    public static void main(String[] args)
    {
        int arr[] = {12,345,2,6,7896};
        EvenDigitsCount obj = new EvenDigitsCount();
        int result = obj.evenDigitsCount(arr);
        System.out.println(result);
    }
    
}
