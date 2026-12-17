package CollectionFrameWorksInJava;

import java.util.*;

public class DequeDemo
{
    public static void main(String[] args) {
        demoArrayDeque();
    }

    public static void demoArrayDeque()
    {
        Deque<Integer> myDeque = new ArrayDeque<>();

        //Insert
        myDeque.push(1);
        System.out.println(myDeque);

        myDeque.offer(2);
        System.out.println(myDeque);

        System.out.println(myDeque.poll());

        System.out.println(myDeque.pollFirst());

        System.out.println(myDeque.pollLast());

        //queue methods true or false
        myDeque.offerFirst(3);
        System.out.println(myDeque);

        myDeque.offerLast(4);
        System.out.println(myDeque);

        myDeque.add(5);
        System.out.println(myDeque);

        myDeque.addFirst(6);
        System.out.println(myDeque);

        myDeque.addLast(7);
        System.out.println(myDeque);

        System.out.println(myDeque.removeFirst());

        System.out.println(myDeque.removeLast());

        System.out.println(myDeque.remove(4));

        System.out.println(myDeque);

        System.out.println(myDeque.pop());

        System.out.println(myDeque.peek());

        



    }
}
