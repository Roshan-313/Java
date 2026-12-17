public class SinglyLinkedList1 
{
    public static void main(String[] args)
    {
        Node head = null;

        head = insertAtFirst(15, head);
        printList(head);

         head = insertAtFirst(20, head);
         head = insertAtFirst(30, head);
         head = insertAtFirst(40, head);
         head = insertAtFirst(50, head);
        printList(head);


        insertAtMiddle(head ,100 , 15);
        printList(head);
    }

    // public static void testInsertAtStart()
    // {
    //     Node head = null;
    //     printList(head);

    //     head = insertAtFirst(10, head);
    //     printList(head);

    //     head = insertAtFirst(20, head);
    //     head = insertAtFirst(30, head);
    //     head = insertAtFirst(40, head);
    //     head = insertAtFirst(50, head);
    //     printList(head);
    // }

    public static void testInsertAtLast()
    {
        Node head = null;
        printList(head);

        head = insertAtLast(10, head);
        printList(head);

        head = insertAtLast(20, head);
        head = insertAtLast(30, head);
        head = insertAtLast(40, head);
        head = insertAtLast(50, head);
        printList(head);
    }

    // public static void testInsertAtMiddle()
    // {
    //     Node head = null;
    //     printList(head);

        // insertAtMiddle( head,15,15);
        // printList(head);

        // insertAtMiddle(head , 100,30);


        // //head = insertAtMiddle(90, head);

        // insertAtMiddle(head , 100,30);

        // printList(head);
   // }

    public static Node insertAtFirst(int data, Node head)
    {
        Node currNode = new Node();
        currNode.data = data;

        if(head == null)
        {
            head = currNode;
            return head;
        }

        currNode.next = head;
        head = currNode;

        return head;
    }
    public static Node insertAtLast(int data, Node head)
    {
        Node newNode = new Node();
        newNode.data = data;
        newNode.next = null;
        if(head == null)
        {
            return newNode;
        }
        Node temp = head;
        while(temp.next != null)
        {
            temp = temp.next;
        }
        temp.next = newNode;
        return head;
    }

    // public static Node insertAtMiddle(int data , Node head)
    // {
    //     Node newNode = new Node();
    //     newNode.data = data;
    //     newNode.next = null;

    //     if(head == null)
    //     {
    //         head = newNode;
    //         return head;
    //     }
    //     Node temp = head;
    //     while(temp.data != 40 )
    //     {
    //         temp = temp.next;
    //     }
    //     newNode.next = temp.next;
    //     temp.next = newNode;
    //     return head;


    // }/

    public static void insertAtMiddle(Node head,int data,int key)
    {
        Node newNode = new Node();
        newNode.data = data;
        newNode.next = null;

        if(head == null)
        {
            return ;
        }

        Node keyNode = head;

        if(keyNode.data == key)
        {
            head.next = newNode;
        }

        while (keyNode != null && keyNode.data != key) 
        {
            keyNode = keyNode.next;
        }

        newNode.next = keyNode.next;
        keyNode.next = newNode;

    }



    public static void printList(Node head)
    {
        System.out.print("head" + " -> ");
        Node temp = head;
        while(temp != null)
        {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }
}
