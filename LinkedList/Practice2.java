public class Practice2
{
    public static void main(String[] args)
    {
        Node head = null;

        // Insert at start
        head = insertAtStart(100, head);
        head = insertAtStart(200, head);
        head = insertAtStart(300, head);

        printList(head);

        // Insert at end
        head = insertAtEnd(400, head);

        printList(head);

        // Insert after key
        insertAtMiddle(500, 200, head);

        printList(head);

        // Insert before key
        head = insertBeforeKey(900, 300, head);

        printList(head);
    }


    // Insert at Start
    public static Node insertAtStart(int data, Node head)
    {
        Node newNode = new Node();

        newNode.data = data;
        newNode.next = null;

        if(head == null)
        {
            return newNode;
        }

        newNode.next = head;
        head = newNode;

        return head;
    }


    // Insert at End
    public static Node insertAtEnd(int data, Node head)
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


    // Insert After Key
    public static void insertAtMiddle(int data, int key, Node head)
    {
        Node newNode = new Node();

        newNode.data = data;
        newNode.next = null;

        if(head == null)
        {
            return;
        }

        Node temp = head;

        // Search for key
        while(temp != null && temp.data != key)
        {
            temp = temp.next;
        }

        // Key not found
        if(temp == null)
        {
            return;
        }

        // Insert new node after key
        newNode.next = temp.next;
        temp.next = newNode;
    }


    // Insert Before Key
    public static Node insertBeforeKey(int data, int key, Node head)
    {
        Node newNode = new Node();

        newNode.data = data;
        newNode.next = null;

        if(head == null)
        {
            return head;
        }

        // If key is the first node
        if(head.data == key)
        {
            newNode.next = head;

            return newNode;
        }

        Node currNode = head;
        Node prevNode = head;

        // Search for key
        while(currNode != null && currNode.data != key)
        {
            prevNode = currNode;
            currNode = currNode.next;
        }

        // Key not found
        if(currNode == null)
        {
            return head;
        }

        // Insert before key
        newNode.next = currNode;
        prevNode.next = newNode;

        return head;
    }


    // Print Linked List
    public static void printList(Node head)
    {
        System.out.print("head -> ");

        Node temp = head;

        while(temp != null)
        {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

}