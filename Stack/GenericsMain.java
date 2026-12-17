package Stack;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;


public class GenericsMain 
{
    public class Main
{
    public static void main(String[] args)
    {
        StackGenerics<Integer> s1 = new StackGenerics<>(5);

        s1.push(10);
        s1.push(20);
        s1.push(30);

        System.out.println(s1.pop());  // 30
        System.out.println(s1.peek()); // 20

        
        StackGenerics<String> s2 = new StackGenerics<>(5);

        s2.push("Roshan");
        s2.push("Java");

        System.out.println(s2.pop()); // Java

        Box<Integer> myBox = new Box<>(10);
        System.out.println(myBox.get());

        Pair<String, Integer> mypair = new Pair<>("algo",365);
        System.out.println(mypair.toString());

        HashMap<String, Integer> myHashMap = new HashMap<>();
        myHashMap.put("algo",365);

        HashSet<String> myHashSet = new HashSet<>();
        myHashSet.add("virat");

        ArrayList<String> myList = new ArrayList<>();
        myList.add("algo");
        myList.add("algo");
        myList.add("algo");
        myList.add("algo");
        myList.add("algo");
        myList.add("algo");

        myList.remove(0);
        System.out.println();
    }
}
    
}
