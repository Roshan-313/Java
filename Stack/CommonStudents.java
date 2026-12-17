package Stack;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class CommonStudents 
{
    public static void main(String[] args) 
    {
        ArrayList <String> batch1 = new ArrayList<>();
        batch1.add("virat");
        batch1.add("siraj");
        batch1.add("ronaldo");
        batch1.add("dhoni");

        ArrayList<String> batch2 = new ArrayList<>();
        batch2.add("virat");
        batch2.add("rasik");
        batch2.add("bhuvi");
        batch2.add("dinesh");

        ArrayList<String> commonStudents =  getCommonStudents(batch1, batch2);
        System.out.println("Common Students using ArrayList : " +commonStudents);

        ArrayList<String> commonStudents1 = getCommonStudentsFast(batch1, batch2);
        System.out.println("Common Students using HashSet : " +commonStudents1);

        ArrayList<String> commonStudents2 = getCommonStudentsSuperFast(batch1, batch2);
        System.out.println("Common Students  using HashMap : " +commonStudents2);

    }

    public static ArrayList<String> getCommonStudents(ArrayList<String> list1, 
        ArrayList<String> list2)
    {
        ArrayList<String> commonStudents = new ArrayList<>();
        for(String nameList1 : list1)
        {
            if(list2.contains(nameList1))
            {
                commonStudents.add(nameList1);
            }
        }
        return commonStudents;
    }

    public static ArrayList<String> getCommonStudentsFast(ArrayList<String> list1, 
        ArrayList<String> list2)
    {
        ArrayList<String> commonStudents = new ArrayList<>();
        HashSet<String> list1NameSet = new HashSet<>();
        for(String nameList1 : list1)
        {
            list1NameSet.add(nameList1.toLowerCase());
        }
        
        for(String nameList2 : list2)
        {
            if(list1NameSet.contains(nameList2.toLowerCase()))
            {
                commonStudents.add(nameList2);
            }
        }
        return commonStudents;
    }

    public static ArrayList<String> getCommonStudentsSuperFast(ArrayList<String> list1, 
        ArrayList<String> list2)
    {
        ArrayList<String> commonStudents = new ArrayList<>();
        HashMap<String,Integer> list1NameHashMap = new HashMap<>();
        for(String list1Name  : list1)
        {
            list1NameHashMap.put(list1Name.toLowerCase(),1);
        }

        for(String list2Name : list2)
        {
            if(list1NameHashMap.containsKey(list2Name))
            {
                commonStudents.add(list2Name);
            }
        }
        return commonStudents;
    }
    
}
