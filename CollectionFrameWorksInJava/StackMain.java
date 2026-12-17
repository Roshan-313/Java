package CollectionFrameWorksInJava;

public class StackMain 
{
    public static void main(String[] args)
    {
       NewStack myStack = new NewStack(5);

       myStack.push(10);
       myStack.push(20);
       myStack.push(30);
       myStack.push(40);
       myStack.push(50);

       myStack.display();

       System.out.println("The top element is : " + myStack.peek());
       myStack.push(60);

       myStack.pop();
       myStack.pop();
       myStack.pop();
       myStack.pop();
       myStack.pop();

       myStack.pop();

       myStack.push(30);
       myStack.push(40);
       myStack.push(70);

       System.out.println("The top element is : " + myStack.peek());
    }
        
    
}
