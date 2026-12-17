package Queue;

public class MyQueue 
{
    private int[] values;
    private int first = 0;
    private int last = 0;
    private int size = 0;
    private int count = 0;


    public MyQueue(int size)
    {
        this.size = size;
        this.values = new int[size];
    }

    public int enQueue(int value)
    {
        //Queue is full
        if(this.count == this.size)
        {
            return -1;
        }
        // last as reached end , but count is less than the size
        if(this.last == this.size && this.first > 0)
        {
            // loop for count times
            for(int loop = 0; loop < this.count; loop++)
            {
                // Source index this.first copy it to zero
                this.values[loop] = this.values[this.first + loop];
            }
            this.first = 0;
            this.last = this.count;
        }
        this.values[this.last] = value;
        this.first++;
        this.count++;

        return 0;
    }

    public int deQueue(int value)
    {
        if(this.count == 0)
        {
            return -1;
        }
        int index = this.first;
        this.first++;
        this.count--;
        return this.values[index];

    }

    public boolean isEmpty()
    {
        //boolean isEmptyStatus = false;
        // if(first == last && first == 0)
        // {
        //     isEmptyStatus = true;
        // }
        // if(first > last)
        // {
        //     isEmptyStatus = true;
        // }
        // return isEmptyStatus;

        // if(this.count == 0)
        // {
        //     return true;
        // }
        // else
        // {
        //     return false;
        // }

        return (this.count == 0);
    }

    public int getCount()
    {
        return this.count;
    }
    
}
