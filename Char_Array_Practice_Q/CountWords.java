package Char_Array_Practice_Q;

public class CountWords
{
    
    public int countWords(char[] arr)
    {
         int count = 0;

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] != ' ' && (i == 0 || arr[i - 1] == ' '))
            {
                count++;//1
            }
        }
        return count;

        // int count = 1;
        // for(int i = 0; i < arr.length; i++)
        // {
        //     if(arr[i] == ' ')
        //     {
        //         count++;
        //     }
        // }
        // return count;
    }

    public static void main(String[] args)
    {
        char[] arr = {'I',' ','l','o','v','e',' ','J','a','v','a'};
        CountWords obj = new CountWords();
        int result = obj.countWords(arr);
        System.out.println(result);
    }
    
}
