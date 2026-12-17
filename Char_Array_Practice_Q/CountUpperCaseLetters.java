package Char_Array_Practice_Q;

public class CountUpperCaseLetters 
{
    public int countUppercaseLetters(char[] arr)
    {
        int count = 0;
        for(char x : arr)
        {
            if(x >= 'A' && x <= 'Z')
            {
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args)
    {
        char[] arr = {'I','n','U','i','a','N','P','1'};
        CountUpperCaseLetters obj = new CountUpperCaseLetters();
        int result = obj.countUppercaseLetters(arr);
        System.out.println(result);
    }
    
}
