package JavaAssinmentQuestions;

import java.util.Scanner;

public class CheckEligibleToVote 
{
    static boolean  isEligibleToVote(int age)
    {
        return true;
    }
    public  static  void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);

        System.out.println("Enter your age :");
        int age = scn.nextInt();
        if(age > 0)
        {
             if(age >= 18)
             {
                boolean result = isEligibleToVote(age);
                if(result == true) 
                {
                        System.out.println("Yes");
                }
            }
            else
                {
                        System.out.println("No");
                }
        }
        else
        {
            System.out.println();
            System.out.println("Entered age :" +age);
            System.out.println("Enter a valid input ");
            

        }

        scn.close();
        }
        

    }
    

