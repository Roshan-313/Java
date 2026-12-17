package Stack;

public class InterviewQuestionOnStack 
{

    static void reverseArray(int[] arr)
    {
        PracticeStack stack = new PracticeStack(arr.length);

        for(int i = 0; i < arr.length; i++)
        {
            stack.push(arr[i]);
        }

        //pop and store
        for(int i = 0; i < arr.length; i++)
        {
            arr[i] = stack.pop();
        }

    }



    public static void main(String[] args)
    {
        int[] arr = {10,20,30,40,50};

        reverseArray(arr);
        for(int i = 0; i < arr.length; i++)
        {
            System.out.println(arr[i]);
        }

    }
    
}
