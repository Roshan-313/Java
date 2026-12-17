/*package Stack;

public class Problem1 
{
  

    static  boolean isBalancingExpression(String exp)
    {
        if(exp == null)
        {
            return false;
        }

        MyStack myStack = new MyStack(exp.length());
        boolean isBalanced = true;
        // Read one char at a time from expression
        // loop - start = 0, end = length-1
        for(int i = 0; i < exp.length(); i++)
        {
            char ch = exp.charAt(i);
            if(ch == '(')
            {
                myStack.push(ch);
                continue;
            }
            else if(ch == ')')
            {
                if(myStack.peek() == -1)
                {
                    isBalanced = false;
                    break;
                }
                myStack.pop();

            }

        }
        if(myStack.peek() != -1)
        {
            isBalanced = false;
        }
        return isBalanced;
    }
      public static void main(String[] args)
    {
        System.out.println(isBalancingExpression("((()()()))"));
    }

    
}*/

package Stack;

public class Problem1
{
    static boolean isBalancingExpression(String exp)
    {
        if(exp == null)
        {
            return false;
        }

        MyStack myStack = new MyStack(exp.length());
        boolean isBalanced = true;

        for(int i = 0; i < exp.length(); i++)
        {
            char ch = exp.charAt(i);

            if(ch == '(')
            {
                myStack.push(ch);
            }
            else if(ch == ')')
            {
                if(myStack.peek() == -1)
                {
                    isBalanced = false;
                    break;
                }

                myStack.pop();
            }
        }

        if(myStack.peek() != -1)
        {
            isBalanced = false;
        }

        return isBalanced;
    }

    public static void main(String[] args)
    {
        System.out.println(isBalancingExpression("((()()()))"));
        // System.out.println(isBalancingExpression("(()"));
        // System.out.println(isBalancingExpression("())"));
        // System.out.println(isBalancingExpression("()()"));
    }
}
