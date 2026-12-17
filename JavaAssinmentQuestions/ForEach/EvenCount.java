package JavaAssinmentQuestions.ForEach;

import java.util.Scanner;

public class EvenCount 
{
    static void evenCount(int[] a)
    {
        int count = 0;
        for(int x : a)
        {
            if(x % 2 == 0)
            {
                count++;
            }
        }
        System.out.println("Even number :"+count);
    }
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter size of an array : ");
        int n = scn.nextInt();
        int a[] = new int[n];
        System.out.print("Enter " + n + " array elements :");
        for(int i = 0 ; i < a.length; i++)
        {
            a[i] = scn.nextInt();
        }
       // EvenCount obj = new EvenCount();
    
        //obj.evenCount(a);

    }
    
}
