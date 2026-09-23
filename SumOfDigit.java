public class SumOfDigit 
{
     public static void main(String[] args) {
        int num = 482;
        int first_digit = num/100; //482/100 = 4
        int second_digit = (num/10)%10; //482/10 = 48 then 48%10 = 8
        int third_digit = num%10; //482%10 = 6 
        System.out.println("Sum of Digits of number is: "+(first_digit+second_digit+third_digit));
    }
    
}
