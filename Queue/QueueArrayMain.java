package Queue;

public class QueueArrayMain 
{
    public static void main(String[] args)
    {
        QueueArray queue = new QueueArray(5);

        System.out.println("-----------");
        System.out.println("Initially");
        System.out.println("------------");

        queue.display();

        System.out.println("------------");

        System.out.println(queue.isEmpty());

        System.out.println("-------------");

        System.out.println("\nEnqueue :");
        //1)Create a queue of size 5
        queue.enQueue(10);
        queue.enQueue(20);
        queue.enQueue(30);
        queue.enQueue(40);
        queue.enQueue(40);

        System.out.println();
        queue.display();
        System.out.println();

        System.out.println("\nFirst element : " +queue.first());
        System.out.println();

        System.out.println("\nLast Element :"+queue.last());
        System.out.println();

       // System.out.println("\nDequeue :");
        System.out.println("First deleted element :"+queue.deQueue());
        System.out.println();

        System.out.println("\nFirst Element After Dequeue"+queue.first());
        System.out.println();

        System.out.println("\nLast After Dequeue : "+queue.last());
        System.out.println();

        System.out.println("\nDelete remaing Elements :");
        System.out.println("Deleted element :"+queue.deQueue());
        System.out.println("Deleted element :"+queue.deQueue());
        System.out.println("Deleted element :"+queue.deQueue());
        System.out.println("Deleted element :"+queue.deQueue());

        //dispaly after deleting all
        queue.display();

        System.out.println();

        //check isEmpty()
        queue.isEmpty();

        System.out.println();

        //check isfull()
        queue.isFull();

        System.out.println();

        //try another dequeue
        queue.deQueue();
        System.out.println();

        //try first()
        queue.first();
        System.out.println();

        //try last()
        queue.last();
        System.out.println();


        queue.enQueue(10);
        queue.enQueue(20);
        queue.enQueue(30);
        queue.enQueue(40);
        queue.enQueue(50);

        queue.display();
        System.out.println("\nReversed Queue :");
        queue.reverse(queue);

        
        

    }
    
}
