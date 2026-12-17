package Arrays;

public class ArrayDemo 
{
    public static void main(String[] args)
    {
        MyArray myArray = new MyArray();
        System.out.println("Initial Array :");
        myArray.printElements();

        System.out.println("After Inserting At End :");
        myArray.insertAtEnd(10);
        myArray.insertAtEnd(20);
        myArray.insertAtEnd(30);
        myArray.insertAtEnd(40);
        myArray.insertAtEnd(50);
        
        
        myArray.printElements();

       /*  System.out.println("After Inserting At Start :");
        //myArray.insertAtFirst(60);
        myArray.printElements();

        System.out.println("After Inserting  15 At position 2");
        myArray.insertAtAnyPosition(15 , 2);
        myArray.insertAtAnyPosition(55, 4);
        myArray.printElements();*/


        //invalid positions
        // myArray.insertAtAnyPosition(-1,99);
        // myArray.insertAtAnyPosition(7, 100);
        
        // myArray.printElements();

        // myArray.deleteFromEnd();
        // myArray.printElements();

        // myArray.deleteFromStart();
        // myArray.printElements();

        myArray.deleteAtAnyPosition();
        myArray.printElements();
    }
    
}
