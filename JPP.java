import java.util.Scanner;

public class JPP
{
    public static void main(String[] args)
    {
         Scanner scn = new Scanner(System.in);
        //System.out.println("Enter Your age :");
        //System.out.println("Enter your marks :");
        // System.out.println("Enter your age :");
        // System.out.println("Enter your salary :");

        // System.out.println("Enter username :");
        // System.out.println("Enter password 

        //System.out.println("Enter Your Annual Income :");

        // System.out.println("Enter a character :");

        // System.out.println("Enter a first character :");
        // System.out.println("Enter a last Character :");

        System.out.println("Enter a number :");
        //Senior Citizen
        // int age = scn.nextInt();
        // if(age >= 60)
        // {
        //     System.out.println("Senior Citizen.");
        // }
        // else
        // {
        //     System.out.println("Not a Senior Citizen.");
        // }
        
        // Pass or Fail
        // int marks = scn.nextInt();
        // if(marks >= 35)
        // {
        //     System.out.println("Pass");
        // }
        // else
        // {
        //     System.out.println("Fail");
        // }

        //Loan approval
        // int age = scn.nextInt();
        // int salary = scn.nextInt();
        // if(age >= 21 && salary >= 30000)
        // {
        //     System.out.println("Loan Approved.");
        // }
        // else
        // {
        //     System.out.println("Not Eligible For Loan Approval.");
        // }

        //user login
        // String username = scn.next();
        // String password = scn.next();

        // if(username.equals("admin") && password.equals("1234"))
        // {
        //     System.out.println("Login Successfull.");
        // }
        // else
        // {
        //     System.out.println("Invalid Username and Password");
        // }

        //income tax slab
        // int Annual_Income = scn.nextInt();
        // if(Annual_Income <= 250000)
        // {
        //     System.out.println("No Tax");
        // }
        // else if(Annual_Income > 250000 && Annual_Income <= 500000)
        // {
        //     System.out.println(" 5% Tax");
        // }
        // else if( Annual_Income > 500000 && Annual_Income <= 1000000)
        // {
        //     System.out.println(" 20% Tax");
        // }
        // else
        //     {
        //     System.out.println(" 30% Tax");
        //     }

        //Vowel or Consonant

        // char ch = scn.next().charAt(0);
        // if(ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U' ||             ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
        // {
        //     System.out.println("Vowel");
        // }
        // else
        // {
        //     System.out.println("Consonant");
        // }

        // ASCII Values
        // char ch = scn.next().charAt(0);
        // char ch1 = scn.next().charAt(0);
        // for( int i = ch ; i <= ch1 ; i++)
        //     {
        //         System.out.println(i);
        //     }

        //count down

        // int num = scn.nextInt();
        // int reverse = 0;
        // for(int i = 1 ; i <= 5 ; i++)
        //     {
        //         int digit = num % 10;
        //         reverse = reverse * 10 + digit;
        //         num = num / 10;
        //     }
        // System.out.println(reverse );


         //System.out.println("Enter a month (1-12):");
        //int m = scn.nextInt();

        // search first match
        // int[] arr = {10, 20, 30};

        // System.out.println("Enter target:");
        // int target = scn.nextInt();

        // for (int i = 0; i < arr.length; i++) {

        //     if (arr[i] == target) {
        //         System.out.println("Found at index " + i);
        //         break;
        //     }
        // }


        // days in each month
        // for (int month = 1; month <= 12; month++) {

        //     if (month == m) {

        //         for (int d = 1; d <= 31; d++) {

        //             if ((month == 4 || month == 6 ||
        //                  month == 9 || month == 11) && d <= 30) {
        //                 System.out.println(d);
        //             }

        //             else if (month == 2 && d <= 28) {
        //                 System.out.println(d);
        //             }

        //             else if (month == 1 || month == 3 ||
        //                      month == 5 || month == 7 ||
        //                      month == 8 || month == 10 ||
        //                      month == 12) {
        //                 System.out.println(d);
        //             }
        //         }
        //     }
        // }

        //power using method
        // System.out.println("Enter a base :");
        // int b = scn.nextInt();
        // System.out.println("Enter a Exponent:");
        // int e = scn.nextInt();
        // int result = 1;
        // for(int i = 1 ; i <= e ; i++)
        //     {
        //         result =  result * b;
        //     }
        // System.out.println(result);

         //System.out.println("Enter a month (1-12):");
        //int m = scn.nextInt();

        // search first match
        // int[] arr = {10, 20, 30};

        // System.out.println("Enter target:");
        // int target = scn.nextInt();

        // for (int i = 0; i < arr.length; i++) {

        //     if (arr[i] == target) {
        //         System.out.println("Found at index " + i);
        //         break;
        //     }
        // }


        // days in each month
        // for (int month = 1; month <= 12; month++) {

        //     if (month == m) {

        //         for (int d = 1; d <= 31; d++) {

        //             if ((month == 4 || month == 6 ||
        //                  month == 9 || month == 11) && d <= 30) {
        //                 System.out.println(d);
        //             }

        //             else if (month == 2 && d <= 28) {
        //                 System.out.println(d);
        //             }

        //             else if (month == 1 || month == 3 ||
        //                      month == 5 || month == 7 ||
        //                      month == 8 || month == 10 ||
        //                      month == 12) {
        //                 System.out.println(d);
        //             }
        //         }


          //power using method
        System.out.println("Enter a base :");
        int b = scn.nextInt();
        System.out.println("Enter a Exponent:");
        int e = scn.nextInt();
        int result = 1;
        for(int i = 1 ; i <= e ; i++)
            {
                result =  result * b;
            }
        System.out.println(result);


        scn.close();
    }
    
}
