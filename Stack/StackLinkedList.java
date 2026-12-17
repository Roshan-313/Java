package Stack;
class Node 
{
    int data;
    Node next;
    
    Node(int data)
    {
        this.data = data;
        next = null;
    }
}

public class StackLinkedList 
{
    Node top;

    StackLinkedList()
    {
        top = null;// no words is created
    }

    //push()
    public void push(int value)
    {
        Node newNode = new Node(value); //Created a Node that should be inserted

        newNode.next = top;//its Holding haeds address
            
        top = newNode;//head is now pointing to newNode head --> 40 --> 30 --> 20 --> 10

        System.out.println(value+ " Pushed");
    }  
    
    //pop()
    public int pop()
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
            return -1;
        }
        int value = top.data;//store value before deleting so that v dont lose it

        top = top.next;//this deletes first value

        return value;//temporarily we had stored value in value variable 
    }

    //peek()
    public int peek()
    {
        if(isEmpty())
        {
            System.out.println("Stack is empty");
            return -1;
        }

        return top.data;
    }

    //peek at position
    //position starts from 1 (top == position)
    public int peek(int position)
    {
        if(position <= 0)
        {
            System.out.println("Invalid Position");
            return -1;
        }

        Node temp = top;

        int count = 1;//count will remember the position of temp

        while(temp != null && count < position)
        {
            temp = temp.next;
            count++;
        }

        if(temp == null)
        {
            System.out.println("Position does not exist");
            return -1;
        }

        return temp.data;

    }

    //isEmpty()
    public boolean isEmpty()
    {
        return top == null;
    }

    //display()
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Stack is empty");
            return;
        }

        Node temp = top;
        while (temp != null)
        {

            System.out.println(temp.data);
            System.out.println("------");
            temp = temp.next;
        }
    }
    
}