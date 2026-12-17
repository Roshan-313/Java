package CollectionFrameWorksInJava;
import java.util.*;
public class NewStack
{
    int size;
    ArrayList<Integer> stackList;

    public NewStack(int size)
    {
        
        this.size = size;
        this.stackList = new ArrayList<>(size);
    }

    public void push(int value)
    {
        if(stackList.size() == this.size)
        {
            System.out.println("Stack List is full");
            return;
        }
        stackList.addLast(value);
    }

    public int pop()
    {
        if(stackList.isEmpty())
        {
            System.out.println("Stack List is empty");
            return -1;
        }
        int value = stackList.removeLast();
        return value;
    }

    public int peek()
    {
        if(stackList.isEmpty())
        {
            System.out.println("Stack List is Empty");
            return -1;
        }
        int value = stackList.getLast();
        return value;
    }

    public void display()
    {
        if(stackList.isEmpty())
        {
            System.out.println("Stack is Empty : ");
            return;
        }

        for(int index = stackList.size() - 1; index >= 0; index --)
        {
            System.out.println(stackList.get(index));
        }
    }



    
}
