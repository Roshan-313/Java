
package Queue;

public class QueueArray
{
    int size;
    int front;
    int rear;
    int[] queue;

    QueueArray(int size)
    {
        this.size = size;
        front = -1;
        rear = -1;
        queue = new int[size];
    }

    // Enqueue()
    public void enQueue(int value)
    {
        if(isFull())
        {
            System.out.println("Queue is full");
            return;
        }

        rear++;
        queue[rear] = value;

        System.out.println(value + " Value Inserted");
    }

    // Dequeue()
    public int deQueue()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return -1;
        }

        front++;
        int removed = queue[front];

        System.out.println("Removed Value : " + removed);

        return removed;
    }

    // isEmpty()
    public boolean isEmpty()
    {
        return front == rear;
    }

    // isFull()
    public boolean isFull()
    {
        return rear == size - 1;
    }

    // First()
    public int first()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return -1;
        }

        return queue[front + 1];
    }

    // Last()
    public int last()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return -1;
        }

        return queue[rear];
    }

    // Display()
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return;
        }

        System.out.println("Front");

        for(int i = front + 1; i <= rear; i++)
        {
            System.out.println(queue[i]);
            System.out.println("--------");
        }

        System.out.println("Rear");
    }

    public void reverse(QueueArray queue)
    {
        if(isEmpty())
        {
            System.out.println("Queue is Full");
            return;
        }

        for(int i = rear; i >= front + 1; i--)
        {
            System.out.println(queue.queue[i]);
            System.out.println("--------------");
        }
    }
}
