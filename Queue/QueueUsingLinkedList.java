package Queue;


//Queue using linked list
//Insertion : Rear
//Deletion : front
//FIFO(first in first out)
//Time Complexity :
//Enqueue : O(1)
//Dequeue : O(1)
//peek : O(1)
//dispaly : O(n)
//isEmpty() : O(1)
//Space complexity : one node uses O(1) space therefore total space used is O(n)
public class QueueUsingLinkedList 
{
    //Inititally queue has no nodes
    //hence , front = null, rear = null
    //front points to set  1st node
    //rear points to last node
    Node front;//null
    Node rear;//null
    
    QueueUsingLinkedList()
    {
        front = null;//For safety u have to use this even thoughjava has already set this
        rear = null;
    }

    //isEmpty()
    public boolean isEmpty()
    {
        return front == rear;
    }

    //enqueue
    public void enQueue(int value)
    {
        //step 1 : create a new node
        Node newNode = new Node(value);

        //step 2 : check if the queue is empty
        if(isEmpty())
        {
            front = newNode;
            rear = newNode;
        }

        //step 3 : queue already has nodes
        else
        {
            rear.next = newNode;//connect last node to new node
            rear = newNode;//move rear 
        }

        System.out.println(value + "Inserted");
    }

    //deQueue
    public int deQueue()
    {
        //step 1 : check if it is empty
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }

        //step 2 : store deleted value
        int value = front.data;

        //step 3 : move front
        front = front.next;

        //step 4: If Queue became empty, rear also become null
        if(front == null)
        {
            rear = null;
        }

        //return deleted value
        return value;
    }

    //peek() or front()
    public int peek()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return -1;
        }

        return front.data;
    }

    //display()
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return;
        }

        Node temp = front;

        while (temp.next != null) 
        {
            System.out.println(temp.data);

            if(temp.next != null)
            {
                System.out.println("-->");
            }

            temp = temp.next;
            
        }

        System.out.println("<--Rear");
    }
}
