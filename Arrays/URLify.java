package Arrays;    
public class URLify
{
    // public static String replaceSpaces(String url)
    // {
    //     String result = "";

    //     for (int i = 0; i < url.length(); i++)
    //     {
    //         char ch = url.charAt(i);

    //         if (ch == ' ')
    //         {
    //             result = result + "%20";
    //         }
    //         else
    //         {
    //             result = result + ch;
    //         }
    //     }

    //     return result;
    // }

    public static  char[] replaceSpaces(char[] arr)
    {
    
        int spaces = 0;
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] == ' ')
            {
                spaces++;
            }
        }

        char[] result = new char[arr.length + spaces * 2];
        int j = 0;
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] == ' ')
            {
                result[j] = '%';
                result[j+1] = '2';
                result[j+2] = '0';
                j = j + 3;
            }
            else
            {
                result[j] = arr[i];
                j++; 
            }
        }
        return result;
    }

    public static void main(String[] args)
    {
        //String url = "http://a.com/b form/ submit";
       // char[] arr = url.toCharArray();
       char[] arr = {'a',' ','b',' ','c',' '};

        System.out.println(replaceSpaces(arr));
    }
}


