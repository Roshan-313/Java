package Char_Array_Practice_Q;

public class CountGivenCharAppears 
{
    public int countGivenCharApperas(char[] arr)
    {
        int count = 0;
        for(char x : arr)
        {
            if(x == 'a')
            {
                count++;
            }
        }
        return count;
        
    }
    public static void main(String[] args)
    {
        char[] arr = {'b','a','n','a','n','a'};
        CountGivenCharAppears obj = new CountGivenCharAppears();
        int result = obj.countGivenCharApperas(arr);
        System.out.println(result);
    }
    
}
