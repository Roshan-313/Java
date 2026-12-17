package Stack;

public class RemoveDuplicates 
{
    static String removeDuplicates(String str)
    {
        if(str.length() == 0)
        {
            return "";
        }

        PracticeStack stack = new PracticeStack(str.length());
        stack.push(str.charAt(0));
        for(int i = 1; i < str.length(); i++)
        {
            if(!stack.isEmpty() && str.charAt(i) == stack.stackTop())
            {
                stack.pop();
            }
            else
            {
                stack.push(str.charAt(i));
            } 
        }

        String result = "";

        while (!stack.isEmpty())
        {
            result = stack.pop() + result;
        }

        return result;

    }
    public static void main(String[] args)
    {
        String str = "abbaca";
        System.out.println(removeDuplicates(str));
    }
    
}
