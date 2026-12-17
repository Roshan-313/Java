package Stack;

public class PracticeStackMain 
{
    public static void main(String[] args)
    {
        PracticeStack stack = new PracticeStack(25);

        //1) - Create stack of size 5
        // stack.push(11);
        // stack.push(12);
        // stack.push(13);

        //stack.dispaly();

        //2)push elements
        // stack.push(5);
        // stack.push(10);
        // stack.push(15);

        //3) peek elements
        // System.out.println("Stack Top : "+stack.stackTop());

        // System.out.println(" At Position 1 : "+stack.peek(1));
        // System.out.println("At Position 2 : "+stack.peek(2));

        //4) - push 1 to 10
        // stack.push(1);
        // stack.push(2);
        // stack.push(3);
        // stack.push(4);
        // stack.push(5);
        // stack.push(6);
        // stack.push(7);
        // stack.push(8);
        // stack.push(9);
        // stack.push(10);

        // stack.display();

        // stack.bottomToTop();

        // stack.pop();
        // stack.pop();
        // stack.pop();
        // stack.pop();
        // stack.pop();
        // stack.pop();
        // stack.pop();
        // stack.pop();
        // stack.pop();
        // stack.pop();

        // stack.display();

        // System.out.println("\nDisplay Stack Elements using peek()");
        // System.out.println(stack.peek(1));
        // System.out.println(stack.peek(2));
        // System.out.println(stack.peek(3));
        // System.out.println(stack.peek(4));
        // System.out.println(stack.peek(5));
        // System.out.println(stack.peek(6));
        // System.out.println(stack.peek(7));
        // System.out.println(stack.peek(8));
        // System.out.println(stack.peek(9));
        // System.out.println(stack.peek(10));
        
        // System.out.println("\nElements Count : "+stack.count());

        // //Insert Element At bottom of stack
        // stack.insertAtBottom(20);
        // System.out.println("\nAfter Inserting At Bottom Of the Stack");
        // stack.display();

        // System.out.println("\nReverse The Complete Stack");
        // stack.bottomToTop();

        stack.push(1);
        stack.push(2);
        stack.push(5);
       // stack.push(16);
        //stack.push(11);
        
        // stack.sortStack(stack);
        // stack.display();


        //System.out.println("\nMiddle Elemnt : "+stack.getMiddleElement(stack));

        System.out.println("\nRemove Middle Element : "+stack.removeMiddleElement(stack));

         System.out.println();
        stack.display();

        // System.out.println("\nDuplicate Elements are");
        // stack.duplicateElemnts(stack);
        // stack.display();

        //System.out.println("\nPalindrome or not : "+stack.isPalindrome(stack));

        // stack.removeEvenNumbers(stack);
        // stack.display();


        
        






    }
    
}
