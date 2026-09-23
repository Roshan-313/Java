package JavaAssinmentQuestions;
import java.util.*;
public class MonthlyElectricityBill 
{
    static float getElectricityBill(float units , float Rs)
    {
        return units * Rs;

    }
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter units :");
        float units = scn.nextFloat();
        System.out.print("Enter Rs per unit : ");
        float Rs = scn.nextFloat();

           if(units > 0 && Rs > 0)
           {
                float result =  getElectricityBill(units,Rs);

                System.out.println("The total amount for " + units + 
                   " units at Rs. " + Rs + 
                   " per unit is Rs. " + result);
           }
           else
           {
                System.out.println();
                System.out.println("Entered units " +units);
                System.out.println("Enter a valid input.");
           }
        scn.close();
        
    }
    
}
