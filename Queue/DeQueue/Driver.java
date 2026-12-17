package Queue.DeQueue;

public class Driver 
{
    public static void main(String[] args)
    {
        DeQueueArray dq = new DeQueueArray(5);

        System.out.println("Insert at rear");
        dq.insertRear(10);
        dq.insertRear(20);
        dq.insertRear(30);
        dq.insertRear(40);

        System.out.println();

        dq.insertFront(5);
        dq.insertFront(2);

        dq.dispaly();

        System.out.println();

        System.out.println("Delerte Front :"+dq.deleteFront());
        dq.dispaly();

        System.out.println();

        System.out.println("Delete rear :" +dq.deleteRear());
        dq.dispaly();

        System.out.println();

        System.out.println("Insert rear");
        dq.insertRear(50);
        dq.dispaly();

        System.out.println();

        System.out.println("Insert front");
        dq.insertFront(11);
        dq.dispaly();
        
    }
    
}
