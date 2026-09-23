public class DaysToYears 
{
    public static void main(String[] args) {
        int total_days = 550;
        System.out.println("Total Days are: "+total_days+"\n");
        int years = total_days/365; //550/365 = 1 year
        int remaining_days = total_days%365; //550%365 = 185
        int months = remaining_days/30; //185/30 = 6
        int days = remaining_days%30; //185%30 = 5
        System.out.println(years+" Year "+months+" Months "+days+ " Days");

    }
    
}
