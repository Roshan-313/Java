public class ReverseNumber 
{
    public static void main(String[] args) {
        int num = 527;

        //Method 1:Without using loop
        int a = num/100; // 527/100 = 5 --> First digit
        int b = (num/10)%10; // 527/10 = 52%10 = 2 --> Second digit
        int c = num%10; //527%10 = 7 --> Third Digit

        int reversed = c*100+b*10+a;
        System.out.println("Reversed number is: "+reversed);

        //Method 2: Using loop
        int rev = 0;
        while(num>0){
            int digit = num%10; //527%10=7 then 52%10=2 then 5%10=5
            rev = rev*10+digit; //0*10+7=7 then 7*10+2=72 then 72*10+5=725
            num/=10; //527/10=52 then 52/10=5 then 2/10=2
        }
        System.out.println("Reversed Number: "+rev);
    }
    
}
