public class Pract 
{
    public static void main(String[] args)
    {
        Node head = null;

        head = insertAtFirst(100, head);
        head = insertAtFirst(200, head);
        head = insertAtFirst(300, head);

        printList(head);


    }

    public static Node insertAtFirst(int data,Node head)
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
