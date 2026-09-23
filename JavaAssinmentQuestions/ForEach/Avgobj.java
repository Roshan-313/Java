package JavaAssinmentQuestions.ForEach;

public class Avgobj 
{
    int avg(int []arr)
    {
        int sum = 0;
        int avg = 0;
        for(int x : arr)
        {
            sum = sum + x;
            avg = sum / arr.length;
        }
        return avg;
    }
    public static void main(String[] args)
    {
        int arr[] = {12, 15, 45, 78, 90};
        Avgobj obj = new Avgobj();
        int result = obj.avg(arr);
        System.out.println("Average = " +result);
    }
    
}
