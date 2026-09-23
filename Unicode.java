public class Unicode 
{
    public static void main(String[] args)
    {
        for(int i=0x0C80; i<=0x0CFF; i++)//0x is written to understand computer it is in hexadecimal format
        {
            System.out.println("U+" + Integer.toHexString(i).toUpperCase()
        + " = " + (char) i);// Convert i to hexadecimal,Add separator,Convert i to character
        }
    }
    
}
