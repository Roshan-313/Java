
package Char_Array_Practice_Q;

public class EncryptionAndDecryption
{
    
    public static void printElementInArr(char[] message)
    {
        for(char ch : message)
        {
            System.out.print(ch);
        }
    }


    public static void miniEncryption(char[] message)
    {
        for(int i = 0; i < message.length; i++)
        {
            // char ch = message[i];

            // if(ch == 'a' || ch == 'A' || ch == 'e'|| ch == 'E' || ch == 'i' || ch == 'I'
            //  || ch == 'o' || ch == 'O' || ch == 'u' || ch == 'U')
            // {
            //     message[i] = '*';
            // }

            message[i] = (char)(message[i] + 23 +i);
        }
    }

    public static void miniDecryption(char[] message)
    {
        for(int i = 0; i < message.length; i++ )
        {
           message[i] = (char) (message[i] - 23 - i);
        }
    }



    public static void printMessage(char[] message)
    {
        for(int i = 0; i < message.length; i++)
        {
           System.out.print(message[i]);
        }
    }

    public static void main(String[] args)
    {
        String msg = "Hi Hamza, How are you?";
        char[] message = msg.toCharArray();
        System.out.println("Original Message :");
        printElementInArr(message);
        System.out.println();
        System.out.println("Encrypted Message :");
        miniEncryption(message);
        printMessage(message);
        System.out.println();
        System.out.println("Decrypted Message :");
        miniDecryption(message);
        printMessage(message);

    }
}
