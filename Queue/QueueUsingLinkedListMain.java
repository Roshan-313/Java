package Queue;

public class QueueUsingLinkedListMain 
{
    public static void main(String[] args)
    {
        QueueUsingLinkedList queue = new QueueUsingLinkedList();
        
        System.out.println("---------");
        System.out.println("Initially");
        System.out.println("----------");

        queue.display();

        System.out.println();

        System.out.println("Is Empty : "+queue.isEmpty());//true

        System.out.println("\n---------");
        System.out.println("Enqueue");
        System.out.println("----------");

        queue.enQueue(10);
        queue.enQueue(20);
        queue.enQueue(30);
        queue.enQueue(40);
        queue.enQueue(50);

        System.out.println();

        queue.display();

        System.out.println();

        System.out.println("\n---------");
        System.out.println("Dequeue");
        System.out.println("----------");

        System.out.println("Removed one element : "+queue.deQueue());

        System.out.println();

        queue.display();

        System.out.println();

        System.out.println("-------------");

        System.out.println(queue.deQueue());
        System.out.println(queue.deQueue());
        System.out.println(queue.deQueue());
        System.out.println(queue.deQueue());

        System.out.println();

        queue.display();

        System.out.println();

        System.out.println("Is Empty :"+queue.isEmpty());

        System.out.println();

        System.out.println("Try one more deQueue");

        System.out.println(queue.deQueue());

        System.out.println();

        System.out.println("Try Peek");

        System.out.println(queue.peek());

    }


}
