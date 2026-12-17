package Stack;

public class DynamicStack 
{
    int size;
    int top;
    int[] stack;

    DynamicStack(int size)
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
            int[] newStack = new int[size * 2];

            for(int i = 0; i <= top; i++)
            {
                newStack[i] = stack[i];
            }

            stack = newStack;
            size = size * 2;

            System.out.println("Stack size doubled: " + size);
        }

        top++;
        stack[top] = value;
    }

    int pop()
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
            return -1;
        }

        return stack[top--];
    }

    int stackTop()
    {
        if(isEmpty())
        {
            return -1;
        }

        return stack[top];
    }

    void display()
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
            return;
        }

        for(int i = top; i >= 0; i--)
        {
            System.out.println(stack[i]);
        }
    }

    public static void main(String[] args)
    {
        DynamicStack s = new DynamicStack(3);

        s.push(10);
        s.push(20);
        s.push(30);

        // Stack is full, capacity doubles
        s.push(40);
        s.push(50);
        s.push(60);

        // Capacity doubles again
        s.push(70);

        System.out.println("Stack Elements:");
        s.display();

        System.out.println("Top Element: " + s.stackTop());
        System.out.println("Removed Element: " + s.pop());
    }
    
}
