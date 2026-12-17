package Char_Array_Practice_Q;

public class PasswordValidation 
{
    public static  void isPasswordValid(char[] arr)
    {
        //char[]  special = {'@','#','$','%','+','*'};
        boolean passwordLength = false;
        boolean isUppercase = false;
        boolean isLowerCase = false;
        boolean isdigitFound = false;
        boolean isSpecialCharFound = false;

        for(int i = 0; i < arr.length; i++)
        {
            int ch = arr[i];
            if(arr.length >= 8)
            {
                passwordLength = true;
            }
            if(ch >= 'A' && ch <= 'Z')
            {
                isUppercase = true;
            }
            if(ch >= 'a' && ch <= 'z')
            {
                isLowerCase = true;
            }
            if( ch == '@' || ch == '$' || ch  == '*')
            {
                isSpecialCharFound = true;
                
            }
            if(ch  >= '0' && ch  <= '9')
            {
                isdigitFound = true;
            }
        }

        if(passwordLength == true && isLowerCase == true && isUppercase == true
            && isSpecialCharFound == true && isdigitFound == true)
            {
                System.out.println("Password is correct");
            }
        else
        {
            System.out.println("Password Invalid");
            if(passwordLength == false)
            {
                System.out.println("Enter at leat 8 character");
            }
            if(isUppercase == false)
            {
                System.out.println("Password should contain uppercase character 'A' to 'Z'");
            }
            if(isLowerCase == false)
            {
                System.out.println("Password should contain lowercase character 'a' to 'z'");
            }
            if(isSpecialCharFound == false)
            {
                System.out.println("Password must contain atleast one special character '@' '$' '*'");
            }
            if(isdigitFound == false)
            {
                System.out.println("Enter atleast one digit");
            }
            
        }

    }
    public static void main(String[] args)
    {
        //char[] arr = {'P','a','s','s','w','o','r','d','6','1','2','3'};
        char[] arr = {'a','a','a','a','a','a','a'};
        isPasswordValid(arr);
    }

    
}
