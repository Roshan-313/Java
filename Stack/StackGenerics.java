
package Stack;

public class StackGenerics<T>
{
    private int top = -1;
    private int size;
    private Object[] values;

    public StackGenerics(int sizeOfStack)
    {
        values = new Object[sizeOfStack];
        size = sizeOfStack;
    }

    public void push(T value)
    {
        if(top == size - 1)
        {
            System.out.println("Stack is full");
            return;
        }

        top++;
        values[top] = value;
    }

    @SuppressWarnings("unchecked")
    public T peek()
    {
        if(top == -1)
        {
            System.out.println("Stack is empty");
            return null;
        }

        return (T) values[top];
    }

    @SuppressWarnings("unchecked")
    public T pop()
    {
        if(top == -1)
        {
            System.out.println("Stack is empty");
            return null;
        }

        T value = (T) values[top];
        values[top] = null;
        top--;

        return value;
    }
}
