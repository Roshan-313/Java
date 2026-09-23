package JavaAssinmentQuestions.ForEach;

public class ForeachDemo 
{
    static void traverse(int[] arr)
    {
        for(int x : arr)
        {
            System.out.print(x);
            if(x < arr.length)
            {
                System.out.print(",");
            }
        }
    }
    public  static void main(String[] args)
    {
        int arr[] = {1, 2, 3, 4};
        traverse(arr);
        //traverse(new int[]{1, 2, 3, 4});//anonymous array
    }
    
}
