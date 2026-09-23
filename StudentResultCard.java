import java.util.Scanner;

public class StudentResultCard 
{
    
    static String name1;
    static int total_marks;
    static char garde;
    static String result;

    static void average(int a, int b, int c, int d, int e) {

    int sum = a + b + c + d + e;
    total_marks = sum;

    // Check whether the student failed in any subject
    if (a < 35 || b < 35 || c < 35 || d < 35 || e < 35) {
        garde = 'F';
        result = "Fail";
        result_card(garde);
        return;
    }

    double avg = sum / 5.0;
    grade(avg);
}

    static void grade(double avg) {

        if (avg >= 85 && avg <= 100) {
            garde = 'O';       // A+ cannot be stored in a char
            result = "Excellent";
        }
        else if (avg >= 75) {
            garde = 'A';
            result = "Very Good";
        }
        else if (avg >= 65) {
            garde = 'B';
            result = "Good";
        }
        else if (avg >= 55) {
            garde = 'C';
            result = "Pass";
        }
        else {
            garde = 'F';
            result = "Fail";
        }

        result_card(garde);
    }

    static void result_card(char g) {
        System.out.println("\n----- RESULT CARD -----");
        System.out.println("Name : " + name1);
        System.out.println("Total marks : " + total_marks);
        System.out.println("Grade : " + g);
        System.out.println("Result : " + result);
    }

    public static void main(String[] args) {

        Scanner scn = new Scanner(System.in);

        System.out.print("Enter a student name : ");
        name1 = scn.nextLine();

        System.out.print("Enter marks of each subject : ");

        int m1 = scn.nextInt();
        int m2 = scn.nextInt();
        int m3 = scn.nextInt();
        int m4 = scn.nextInt();
        int m5 = scn.nextInt();

        average(m1, m2, m3, m4, m5);

        scn.close();
    }
    
}
