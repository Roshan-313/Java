package Arrays;

public class ReverseString 
{
    public static void  reverseString(char[] str)
    {
        int left = 0;
        int right = str.length-1;
        char temp = 0;
        while(left < right)
        {
            temp = str[left];
            str[left] = str[right];
            str[right] = temp;
            left++;
            right--;

        }
    }

    public static void printReverseString(char[] str)
    {
       for(int i = 0; i < str.length; i++)
       {
        System.out.print(str[i] );
       }
    }
    public static void main(String[] args)
    {
        String str = "ROSHAN";
        char[] string = str.toCharArray();
        reverseString(string);
        printReverseString(string);
    }

    
}
