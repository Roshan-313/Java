package Queue;

public class MainCircularQueue 
{
    public static void main(String[] args)
    {
        CircularQueue q = new CircularQueue(7);
        q.enQueue(10);
        q.enQueue(20);
        q.enQueue(30);
        q.enQueue(40);
        q.enQueue(50);
        q.enQueue(60);
        
        System.out.println();

        q.display();

        System.out.println();

        System.out.println("Deleted :"+q.deQueue());
        System.out.println("Deleted :"+q.deQueue());

        System.out.println();

        q.display();

        System.out.println();

        q.enQueue(70);
        q.enQueue(80);

        System.out.println();

        q.display();

    }
    
}
