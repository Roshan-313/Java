package CollectionFrameWorksInJava;

import java.util.*;

public class QueueUsingStacks 
{

    Deque<Integer> addStack = new ArrayDeque<>();
    Deque<Integer> removeStack = new ArrayDeque<>();

    public void enQueue(Integer data)
    {
        addStack.push(data);
    }

    public Integer deQueue(int data)
    {
        //1. If you have elements in remove stack then remove it and return it
        //2. if remove stack is empty and addStack is not empty
        // 2.1 pop one by one all elements from addStack and push them to remove stack
        // 2.2 pop one element from addStack and return 
        //3. addstack is empty it is negative case
        if(!removeStack.isEmpty())
        {
            return removeStack.pop();
        }

        if(removeStack.isEmpty() && (!addStack.isEmpty()))
        {
            while (!addStack.isEmpty()) 
            {
                removeStack.push(addStack.pop());   
            }
        }

        if(addStack.isEmpty() && removeStack.isEmpty())
        {
            return -1;
        }

        return removeStack.pop();
    }

    public Integer peek()
    {
       if(addStack.isEmpty() && removeStack.isEmpty())
        {
            return -1;
        }

        return removeStack.peek();
    }

    


    
}
