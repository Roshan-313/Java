package JavaAssinmentQuestions;

public class BusFare 
{
    static  double busFare(double distanceKm , boolean seniorcitizen)
    {
        double fare = 10 + 2 * distanceKm;
        if(seniorcitizen == true)
        {
            fare = fare / 2;
        }
        return fare;
        
    }
    public static void main(String[] args)
    {
        double result = busFare(0,false);
        System.out.println(result);

    }
    
}
