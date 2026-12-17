package Char_Array_Practice_Q;

import java.util.Arrays;

public class CountVowelsAndConsonants 
{
    public int[] countvowelsAndConsonants(char[] arr)
    {
        int VowelsCount = 0;
        int ConsonantsCount = 0;
        for(int i = 0; i < arr.length; i++)
        {
            char ch = arr[i];
            if(ch== 'a' || ch == 'e' || ch =='i' || ch == 'o' || ch == 'u')
            {
                VowelsCount++;
            }
            else
            {
                ConsonantsCount++;
            }
        }
        return new int[] {VowelsCount,ConsonantsCount};

    }
    public static void main(String[] args)
    {
        char[] str = {'a','p','p','l','e'};
        CountVowelsAndConsonants obj = new CountVowelsAndConsonants();
        int [] result = obj.countvowelsAndConsonants(str);
        System.out.println(Arrays.toString(result));
    }
    
}
