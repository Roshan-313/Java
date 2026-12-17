package JavaAssinmentQuestions.ForEach;

import java.util.Scanner;

public class UserInputDemo 
{
    void modifyusingforeach(int [] a)
    {
        for(int x : a)
        {
            x = x * 10;
        }
    }

    void display(int [] a)
    {
        for(int x : a)
        {
            System.out.println(x);
        }
    }

    void modifyusingfor(int [] a)
    {
        for(int i = 0; i < a.length; i++)
        {
            
        }

    }
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter size of an array :");
        int n = scn.nextInt();
        int a[] = new int[n];
        System.out.println("Enter " + " n" + " of an array :");
        for(int i = 0 ; i < n ; i++)
        {
            a[i] = scn.nextInt();
        }

        UserInputDemo obj = new UserInputDemo();

        System.out.print("Before Modifying array :" +a);
        obj.display(a);

        System.out.print("After modifying array : " );
        obj.modifyusingforeach(a);
        System.out.print("After modifying array : " );

        System.out.println("Modifying using for :");
        obj.modifyusingfor(a);

        System.out.println("After Modifying :");
        obj.display(a);
        scn.close();
    }
    
}
