
package Arrays;

public class StringDemo
{
    // char[] expandString(char[] str)
    // {
    //     int writeIndex = Calculate_WriteIndex(str);
    //     int readIndex = str.length - 1;

    //     char[] result = new char[writeIndex + 1];

    //     while (readIndex >= 0)
    //     {
    //         int count = str[readIndex] - '0';
    //         char ch = str[readIndex - 1];

    //         while (count > 0)
    //         {
    //             result[writeIndex] = ch;
    //             writeIndex--;
    //             count--;
    //         }

    //         readIndex = readIndex - 2;
    //     }

    //     return result;
    // }

    // int Calculate_WriteIndex(char[] str)
    // {
    //     int count = 0;

    //     for (int i = 1; i < str.length; i = i + 2)
    //     {
    //         count = count + (str[i] - '0');
    //     }

    //     return count - 1;
    // }
// }
    char[] expandString(char[] str)
    {
        int size = 0;
        for(int i = 1; i < str.length; i = i + 2 )
        {
            size = size + (str[i] - '0');
        }

        char[] result = new char[size];

        int k = 0;
        for(int i = 0; i < str.length; i = i + 2)
        {
            char ch = str[i];
            int count = str[i + 1] - '0';

            for(int j = 0; j < count; j++)
            {
                result[k] = ch;
                k++;
            }
        }
        return result;
    }

    public static void main(String[] args)
    {
        char[] str = {'a', '5', 'b', '4', 'c'};

        StringDemo obj = new StringDemo();

        char[] result = obj.expandString(str);

        System.out.println(new String(result));
    }
}
