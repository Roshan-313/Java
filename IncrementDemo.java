public class IncrementDemo 
{
    public static void main(String[] args)
    {
        int count = 10;
        System.out.println(count++);//10
        System.out.println(count);//11
        System.out.println(count++);//11
        System.out.println(count++);//12
        System.out.println(count);//13

        System.out.println(count--);//13
        System.out.println(count);//12
        System.out.println(count--);//12
        System.out.println(count);//11

        System.out.println(++count);//12
        System.out.println(count);//12
        System.out.println(++count);//13
        System.out.println(count);//13

        System.out.println(--count);//12
        System.out.println(--count);//11
        System.out.println(count);//11
        System.out.println(--count);//10
        System.out.println(count);//10

        System.out.println("Assigment");
        int store = count;
        store++;
        System.out.println(store);

        int count1 = 11;
        int count2 = count1++;//11
        System.out.println(count2);//11
        System.out.println(count1);//12

        int a = 12;
        int b = ++a;
        System.out.println(b);
        System.out.println(a);

        System.out.println("Behaviour in expression");
        int c = 10;
        System.out.println(c++ + 5);//15
        System.out.println(c);//11
        System.out.println(++c + 5);//12+5=17
        System.out.println(c);//12


        System.out.println("conf beh in expression");
        int num = 10;
        System.out.println(num++ + ++num);//10+12=22
        

        int num1 = 11;
        System.out.println(num1++ + num1++);//11+12=23

        int num2 = 12;
        System.out.println(num2++ - ++num2);//12-14=-2

        int num3 = 20;
        System.out.println(++num3 + --num3);//21+20=41

        int x = 5, y = 10;
        System.out.println(x++ + ++y);//5+11=16
        System.out.println(x);//6
        System.out.println(y);//11

        int x1 = 4;
        System.out.println(++x1 + x1++);//5+5=10
        System.out.println(x1);//6

        
    }
    
}
