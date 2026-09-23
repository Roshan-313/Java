public class ExactDigits 
{
     public static void main(String[] args) {
        int num = 786;
        int first_digit = num/100; //786/100 = 7
        int second_digit = (num/10)%10; //786/10 = 78 then 78%10 = 8
        int third_digit = num%10; //786%10 = 6 
        System.out.println("First Digit: "+first_digit);
        System.out.println("Second Digit: "+second_digit);
        System.out.println("Third Digit: "+third_digit);
    }
    
}
