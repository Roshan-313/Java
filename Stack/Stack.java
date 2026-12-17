package Stack;

public class Stack 
{
    int size; // object variable
    int top;
    int [] stack;
    
    Stack(int size)// constructer variable
    {
        this.size = size;//current size (this.--> current)
        top = -1;
        stack = new int[size];
    }

    //isEmpty()
    boolean isEmpty()
    {
        return top == -1;
    }

    //isFull()
    boolean isFull()
    {
        return top == size - 1;
    }

    //push()
    void push(int value)
    {
        if(isFull())
        {
            System.out.println("Stack Overflow");
        }
        
        top++;
        stack[top] = value;

        System.out.println(value+"Inserted into Stack");
    }

    //pop()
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

    //peek()
    int peek(int position)
    {
        int index = top - position + 1;
        if(index < 0 || index > top)
        {
            System.out.println("Invalid Position");
            return -1;
        }
        return stack[index];
    }

    //dispaly()
    void dispaly()
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
            return;
        }
        System.out.println("\n Stack Elemnts");

        for(int i = top; i >= 0; i--)
        {
            System.out.println(stack[i]);
        }


    }
}
