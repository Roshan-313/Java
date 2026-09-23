package JavaAssinmentQuestions;

import java.util.Scanner;

public class StudentGrade 
{
    static   float getStudentData(float percentage)
    {
        return percentage;
    }
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter your percentage : ");
        float percentage = scn.nextFloat();

        float result =  getStudentData(percentage);

        if(result > 90)
        {
            System.out.println("A");
        }
        else if(result >= 75 && result <= 90)
        {
            System.out.println("B");
        }
        else if(result >= 60 && result <= 75 )
        {
            System.out.println("C");
        }
        else if(result >= 40 && result <= 60)
        {
            System.out.println("D");
        }
        else
        {
            System.out.println("F");
        }


        scn.close();
    }
    
}
