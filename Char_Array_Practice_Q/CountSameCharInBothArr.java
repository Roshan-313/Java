package Char_Array_Practice_Q;

public class CountSameCharInBothArr 
{
    public int countSameCharInArrays(char[] arr1, char[] arr2)
    {
        int count = 0;
        int i = 0;
        while (i < arr1.length && i < arr2.length)
        {
            if(arr1[i] == arr2[i])
            {
                count++;
            } 
            i++;
        }
        return count;
    }
    public static void main(String[] args)
    {
        //char[] arr1 = {'c','a','r','d'};
        char[] arr1 = {'A','C','B','D','A'};
        //char[] arr2 = {'c','o','r','e'};
        char[] arr2 = {'A','B','B','D','C'};
        CountSameCharInBothArr obj = new CountSameCharInBothArr();
        int result = obj.countSameCharInArrays(arr1,arr2);
        System.out.println(result);
    }
    
}
