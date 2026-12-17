package Integer_Array_Practice_Q;

public class ShoppingCartDiscount 
{
    public int calculateAmountToPay(int [] arr)
    {
        int sum = 0;
        int discount_amount = 0;
        for(int i = 0; i < arr.length; i++)
        {
            sum = sum + arr[i];
        }

        if(sum >= 1000)
        {
            discount_amount = sum / 10;
        }

        return sum - discount_amount;
    }
    public static void main(String[] args)
    {
        int arr[] = {400, 350, 450};
        ShoppingCartDiscount obj = new ShoppingCartDiscount();
        int result = obj.calculateAmountToPay(arr); 
        System.out.println(result);
    }
    
}
