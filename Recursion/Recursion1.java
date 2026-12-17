package Recursion;

public class Recursion1 
{
    public static void main(String [] args)
    {
        printNumbersIncrement(5);
    }

    public static void printNumbersIncrement(int max)
    {
        //Termnation Condition
        if(max == -1)
        {
            return;
        }
        //Logic to handle the current data
        System.out.println(max);

        
        printNumbersIncrement(max);
    }
    
}
