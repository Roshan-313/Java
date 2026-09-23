package JavaAssinmentQuestions.ForEach;

public class SecondLargestNum 
{
    static int secondLargestNum(int [] arr)
    {

        int largest = arr[0];
        int secondLargest = 0;
        for(int x : arr)
        {
            if(x > largest)
            {
                secondLargest = largest;//0   -->12,-->14,-->56,-->82
                largest = x;//-->14,-->56,-->82,-->103
            }
           else if(x > secondLargest && x != largest)
            {
                secondLargest = x;
            }
        }
        return secondLargest;
    }
    public static void main(String[] args)
    {
        int arr[] = {12, 14, 56, 82, 103};
        System.out.println(secondLargestNum(arr));//82
    }
    
}
