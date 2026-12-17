public class practice 
{
    public static void main(String[] args)
    {
        Node newNode = new Node();
        Node head = newNode;

        newNode.data = 100;
        newNode.next = null;

        head = insertAtStart(10, head);
        printList(head);

        head = insertAtEnd(90, head);
        printList(head);    

        head = insertAtMiddle(70,head);
        printList(head);


    }

    public static Node insertAtStart(int data, Node head)
    {
        Node newNode = new Node();
        newNode.data = data;
        newNode.next = null;
        if(head == null)
        {
            head = newNode;
            return head;
        }
        newNode.next = head;
        head = newNode;
        return head;
    }

    public static Node insertAtEnd(int data, Node head)
    {
        Node newNode = new Node();
        newNode.data = data;
        newNode.next = null;
        if(head == null)
        {
            head = newNode;
            return head;
        }
        Node currNode = head;
        while (currNode.next != null) 
        {
            currNode = currNode.next;
            
        }
        
        currNode.next = newNode;
        return head;
        
    }

    public static Node insertAtMiddle(int data, Node head)
    {
        Node newNode = new Node();
        newNode.data = data;
        newNode.next = null;
        if(head == null)
        {
            head = newNode;
            return head;
        }
        int count = 0;
        Node currNode = head;
        while (count < 2) 
        {
            currNode = currNode.next;
            count++;
            
        }
        Node temp = currNode.next;
        currNode.next = newNode;
        newNode.next = temp;
        return head;
    
    }

    public static void printList(Node head)
    {
        System.out.print("head ->");
        Node temp = head;
        while(temp != null)
        {
            System.out.print(temp.data + "->");
            temp = temp.next;

        }
        System.out.println("null");

    }
    
}
