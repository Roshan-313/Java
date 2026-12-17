package Queue.DeQueue;

public class DeQueueArray 
{
    //Step 1 : Declare variables -- blueprint
    int front;
    int rear;
    int size;
    int[] deque;

    public DeQueueArray(int size)
    {
        this.size = size;
        deque = new int[size];

        //intially queue is empty
        front = -1;
        rear = -1;
    }

    //Insert from front
    public void insertFront(int value)
    {
        //step 1: check overflow
        if((front == 0 && rear == size -1) || (front == rear + 1))
        {
            System.out.println("Deque overflow");
            return ;
        }

        //step 2 : empty deque
        if(front == -1)
        {
            front = rear = 0;
        }

        //step 3 : circular moment 
        else if(front == 0)
        {
            front = size - 1;

        }

        //step 4 : move front backward
        else
        {
            front--;
        }

        //step 5 : insert element
        deque[front] = value;
    }

    public void insertRear(int value)
    {
        //step 1 : overflow check
        if((front == 0 && rear == size - 1) || (front == rear - 1))
        {
            System.out.println("deque overflow");
            return ;

        }

        if(front == -1)
        {
            front = rear - 1;
        }

        else if(rear == size - 1)
        {
            rear = 0;
        }

        else
        {
            rear++;
        }

        deque[rear] = value;
    }

    //delete from front 
    public int deleteFront()
    {
        if(front == -1)
        {
            System.out.println("Deque Underflow");
            return -1;
        }

        int value = deque[front];

        if(front == rear)
        {
            front = rear - 1;
        }

        else if(front == size - 1)
        {
            front = 0;
        }

        else
        {
            front++;
        }

        return value;
    }

    
    public int deleteRear()
    {
        if(rear == -1)
        {
            System.out.println("Underflow");
            return -1;
        }

        int value = deque[rear];

        if(front == rear)
        {
            front = rear = -1;
        }

        else if(rear == 0)
        {
            rear = size - 1;
        }

        else
        {
            rear--;
        }
        return  value;
    }

    //display
    public void dispaly()
    {
        if(front == -1)
        {
            System.out.println("Deque is empty");
            return ;
        }

        System.out.println("Deque : " );

        int i = front;

        while (true) 
        {
            System.out.println(deque[i] + " ");

            if(i == rear)
            {
                break;
            }

            i = (i + 1) % size;
            
        }

        System.out.println();
    }
}
