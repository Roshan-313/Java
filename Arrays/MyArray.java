package Arrays;
public class MyArray 
{
    int [] array;//place to store elements 
    int length;//total size of the array
    int rightIndex;//pointing at empty box

    public MyArray()
    {
        length = 5;
        array = new int[5];// [0][0][0][0][0]
        rightIndex = 0;
    }
    
    //insert at end
    public void insertAtEnd(int value)
    {
        if(rightIndex == length)
        {
            System.out.println("Array is full");
            return;
        }
        array[rightIndex] = value;
        rightIndex++;


    }

    // insert At First
    public void insertAtFirst(int value)
    {
        if(rightIndex == length)
        {
            System.out.println("Array is full");
            return ;
        }

        else
        {
            for(int i = rightIndex-1; i >= 0; i--)
            {
               array[i+1] = array[i];
            }
        }
        //insert
        array[0] = value;
        rightIndex++;
    }

    public void insertAtAnyPosition(int value, int position)
    {
        if(rightIndex == length)
        {
            System.out.println("Array is full");
            return ;
        }


        if(position < 0 || position > rightIndex)
        {
            System.out.println("Invalid Position");
            return ;
        }

        //shift and insert

        for(int i = rightIndex-1; i >= position; i--)
        {
            array[i+1] = array[i];

        }

        array[position] = value;
        rightIndex++;


    }

    //delete from end
    public void deleteFromEnd()
    {
        if(rightIndex == 0)
        {
            System.out.println("Array is empty");
            return ;
        }
        array[rightIndex-1] = 0;
        rightIndex--;
        

    }

    //delete from start
    public void deleteFromStart()
    {
        if(rightIndex == 0)
        {
            System.out.println("Array is empty");
            return ;
        }
        for(int i = 0 ; i < rightIndex-1; i++)
        {
            array[i] = array[i+1];
        }
        rightIndex--;
        array[rightIndex] = 0;
    }

    //delete at any position
    public void deleteAtAnyPosition()
    {
        int position = 2;
        if(rightIndex == 0)
        {
            System.out.println("Array is empty");
            return ;
        }
        if(position < 0 || position >= rightIndex)
        {
            System.out.println("Invalid Position");
            return ;
        }

        for(int i = position; i < rightIndex-1; i++)
        {
            array[i] = array[i+1]; 
        }
        rightIndex--;
        array[rightIndex] = 0;

    }


    //print elements

    public void printElements()
    {
        System.out.println("index\tvalue");
        for(int i = 0; i < array.length; i++)
        {
            System.out.println(i +"\t"+array[i]);
        }
        System.out.println("Size : " + rightIndex);
        System.out.println();
    }


}
