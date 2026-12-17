package Stack;

public class TwoStackOneArrayMain 
{
    public static void main(String[] args)
    {
        TwoStackOneArray s = new TwoStackOneArray(6);

        // Insert into Stack 1
        s.push1(10);
        s.push1(20);
        s.push1(30);

        // Insert into Stack 2
        s.push2(40);
        s.push2(50);
        s.push2(60);

        // Display Stack 1
        System.out.println("Stack 1:");
        System.out.println(s.pop1());
        System.out.println(s.pop1());
        System.out.println(s.pop1());

        // Display Stack 2
        System.out.println("Stack 2:");
        System.out.println(s.pop2());
        System.out.println(s.pop2());
        System.out.println(s.pop2());
    }
    
}
