package JavaAssinmentQuestions;



public class ValidMoblieNumber
{

    boolean isValidMobileNumber(String MobileNumber)
    {

        if (MobileNumber == null || MobileNumber.length() != 10)
        {
            return false;
        }

        for (int i = 0; i < MobileNumber.length(); i++)
        {

            if (!Character.isDigit(MobileNumber.charAt(i))) 
            {
                return false;
            }
        }

        char first = MobileNumber.charAt(0);

        return first >= '6' && first <= '9';
    }

    public static void main(String[] args) 
    {

        ValidMoblieNumber obj = new ValidMoblieNumber();

        boolean result = obj.isValidMobileNumber("6363362477");

        System.out.println(result);
    }
    
}
