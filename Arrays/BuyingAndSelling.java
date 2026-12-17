package Arrays;

public class BuyingAndSelling 
{
    public static double getMaxProfit(double[] nums)
    {
        double CurrentProfit = 0;
        double MaximumProfit = 0;

        
        double BuyingPrice = nums[0];

        // for(int i = 0; i < nums.length; i++)
        // {
        //     BuyingPrice = nums[i];
        //     for(int j = i+1; j < nums.length; j++)
        //     {
        //         SellingPrice = nums[j];
        //         CurrentProfit = SellingPrice - BuyingPrice;
        //     }
        //     if(CurrentProfit > MaximumProfit)
        //     {
        //         MaximumProfit = CurrentProfit;
        //     }
        // }
        // return MaximumProfit;

        for(int i = 0; i < nums.length; i++)
        {
            double SellingPrice = nums[i];
            CurrentProfit = SellingPrice - BuyingPrice;
            if(CurrentProfit > MaximumProfit)
            {
                MaximumProfit = CurrentProfit;
            }
            if(nums[i] < BuyingPrice)
            {
                BuyingPrice = nums[i];
            }
        }
        return MaximumProfit;
    }
    public static void main(String[] args)
    {
        double[] nums = {1.5, 2.5, 4.5, 7.5, 1.7, 5.6};
        double result = getMaxProfit(nums);
        System.out.println(result);
    }
    
}
