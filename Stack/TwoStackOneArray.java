package Stack;

public class TwoStackOneArray 
{
    int size;
    int[] arr;
    int top1;
    int top2;

    TwoStackOneArray(int size)
    {
        this.size = size;
        arr = new int[size];

        top1 = -1;
        top2 = size;
    }

    void push1(int value)
    {
        if(top1 + 1 == top2)
        {
            System.out.println("Stack Overflow");
            return;
        }

        top1++;
        arr[top1] = value;
    }

    void push2(int value)
    {
        if(top1 + 1 == top2)
        {
            System.out.println("Stack Overflow");
            return;
        }

        top2--;
        arr[top2] = value;
    }

    int pop1()
    {
        if(top1 == -1)
        {
            System.out.println("Stack 1 is Empty");
            return -1;
        }

        return arr[top1--];
    }

    int pop2()
    {
        if(top2 == size)
        {
            System.out.println("Stack 2 is Empty");
            return -1;
        }

        return arr[top2++];
    }
 
}
