package Queue;
//circular queue using array
//Approach:
//1.one array location is always left empty -- sacrifice;
//bcoz : to avoid ambiguity of empty or full
//2. front points to the empty location before the first element(front = 0)
//3. rear points to the last inserted element
//Empty condition : front == rear
//full condition : (rear+1)%size == front
//bcoz one location is always empty, an array of size N can store only N-1 elemnts
//time complexity : Enqueue -- O(1), Dequeue -- O(1)
//space complexity : O(n)
public class CircularQueue 
{

    int size;
    int front;
    int rear;
    int[] queue;

    //constructor -- creats a circular queue
    //intially : front = 0, rear = 0
    //queue empty bcoz front == rear
    public CircularQueue(int size)
    {
        this.size = size;
        queue = new int[size];
        front = 0;
        rear = 0;
    }

    //check if the position queue is full
    //queue becomes full when next position of rear becomes front
    public boolean isFull()
    {
        return (rear+1) % size == front;
    }

    //check if empty
    //queue is empty when front == rear
    public boolean isEmpty()
    {
        return  front == rear;
    }

    //insert element -- enqueue
    //steps :
    //1.check if queue is full
    //2.move rear one step
    //3.insert element
    public void enQueue(int value)
    {
        if(isFull())
        {
            System.out.println("Queue is full");
            return ;
        }
        rear = (rear + 1) % size;
        queue[rear] = value;
    }

    //Remove Element -- Dequeue
    //steps
    //1.check queue is empty
    //2.move front one step
    //3.delete element
    public int deQueue()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }
        front = (front+1) % size;
        return queue[front];
    }

    //return front element
    public int peek()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }
        return queue[(front+1) % size];
    }

    //display
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return;
        }
        int i = (front+1) % size;
        do 
        {
            System.out.print(queue[i] + " ");
            i = (i+1) % size;
        } while (i != (rear+1) % size);

        System.out.println();
    }

    
}
