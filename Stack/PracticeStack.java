
package Stack;

public class PracticeStack
{
    int size;
    int top;
    int[] stack;

    PracticeStack(int size)
    {
        this.size = size;
        top = -1;
        stack = new int[size];
    }

    boolean isEmpty()
    {
        return top == -1;
    }

    boolean isFull()
    {
        return top == size - 1;
    }

    void push(int value)
    {
        if(isFull())
        {
            System.out.println("Stack is Full");
            return;
        }

        top++;
        stack[top] = value;

        System.out.println(value + " Inserted into stack");
    }

    int pop()
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
            return -1;
        }

        int value = stack[top];
        top--;
        return value;
    }

    int stackTop()
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
            return -1;
        }

        return stack[top];
    }

    int peek(int position)
    {
        int index = top - position + 1;

        if(position < 1 || index < 0 || index > top)
        {
            System.out.println("Invalid Position");
            return -1;
        }

        return stack[index];
    }

    void display()
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
            return;
        }

        System.out.println("\nStack Elements are:");

        for(int i = top; i >= 0; i--)
        {
            System.out.println(stack[i]);
        }
    }

    void bottomToTop()
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
            return;
        }

        System.out.println("\nStack Elements From Bottom to Top");

        for(int i = 0; i <= top; i++)
        {
            System.out.println(stack[i]);
        }
    }

    int count()
    {
        return top + 1;
    }

    void insertAtBottom(int value)
    {
        if(isFull())
        {
            int[] newStack = new int[size * 2];

            for(int i = 0; i <= top; i++)
            {
                newStack[i] = stack[i];
            }
            stack = newStack;
            size = size * 2;
        }

        for(int i = top; i >= 0; i--)
        {
            stack[i+1] = stack[i];
        }
        stack[0] = value;
        top++;
    }

    void sortStack(PracticeStack stack1)
    {
        PracticeStack stack2 = new PracticeStack(stack1.size);

        while(!stack1.isEmpty())
        {
            int value = stack1.pop();

            while(!stack2.isEmpty() && stack2.stackTop() < value)
            {
                stack1.push(stack2.pop());
            }

            stack2.push(value);
        }

        while(!stack2.isEmpty())
        {
            stack1.push(stack2.pop());
        }
    }

    int getMiddleElement(PracticeStack stack)
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
            return -1;
        }

        int middle = top/2;
        return stack.stack[middle];
    }

    int removeMiddleElement(PracticeStack stack)
    {
        PracticeStack temp = new PracticeStack(stack.size);
        if(isEmpty())
        {
            System.out.println("Stack is empty");
            return -1;
        }

        int middle = top / 2;
        for(int i = 0; i < middle; i++)
        {
            temp.push(stack.pop());
        }

        int removed = stack.pop();
        while(!temp.isEmpty())
        {
            stack.push(temp.pop());
        }
        return removed;
    }

    void duplicateElemnts(PracticeStack stack)
    {
        PracticeStack temp  = new PracticeStack(size * 2);

        while (!stack.isEmpty()) 
        {
            int value = stack.pop();

            temp.push(value);
            temp.push(value);
            
        }

        while(!temp.isEmpty())
        {
            stack.push(temp.pop());
        }
    }

    boolean isPalindrome(PracticeStack stack)
    {
        PracticeStack temp = new PracticeStack(size*2);
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
        }

        int count = stack.top + 1;

        for(int i = 0; i < count; i++)
        {
            temp.push(stack.stack[i]);
        }

        for(int i = 0; i < count; i++)
        {
            if(stack.stack[i] != temp.pop())
            {
                return false;
            }
        }
        return true;
  
    }

    void removeEvenNumbers(PracticeStack stack)
    {
        PracticeStack temp = new PracticeStack(size*2);
        while (!stack.isEmpty()) 
        {
            int value = stack.pop();
            if(value % 2 != 0)
            {
                temp.push(value);
            }
            
        }

        while (!temp.isEmpty()) 
        {
            stack.push(temp.pop());
        }

        
    }

    
}
