package JavaAssinmentQuestions.ForEach;

public class SecondLargestobj 
{
    int SecondLargestNum(int [] arr)
    {
        int largest = arr[0];
        int secondlargest = 0;
        for(int x : arr)
        {
            if(x > largest)
            {
                secondlargest = largest;
                largest = x;
                
            }
            else if(x > secondlargest && x != largest )
            {
                secondlargest = x;
            }
        }
        return secondlargest;

    }
    public static void main(String[] args)
    {
        int arr[] = {10, 20, 40, 60, 78 , 90};
        SecondLargestobj obj = new SecondLargestobj();
        int result = obj.SecondLargestNum(arr);
        System.out.println(result);
    }
    
}
