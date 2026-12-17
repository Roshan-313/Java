package CollectionFrameWorksInJava;


import java.util.HashMap;
import java.util.HashSet;

public class GenericsMain 
{
    public static void getDuplicateElements(int [] arr)
    {
        //printing duplicate elements in an array using hashset
        HashSet<Integer> list = new HashSet<>();
        //System.out.println(list.size());

        for(int x : arr)
        {
            if(!list.add(x))//
            {
                System.out.println("Duplicate : " +x);
            }
        }

        System.out.println(list);//10,20,30,40,50

    }

    public static int[] twoSum(int [] arr, int target)
    {
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(arr[0], 0);

        for(int i = 1; i < arr.length; i++)
        {
            if(map.containsKey(target - arr[i]))//
            {
                return new int[]{i,map.get(target - arr[i])};
            }
            map.put(arr[i],i);
        }
        return new int[]{-1,-1};
        
    }

    public static boolean isAnagram(String str1, String str2)
    {
        boolean result = true; // assume positive case : find evidence for negative scenrio
        HashMap<Character,Integer> strMap1 = new HashMap<>();
        HashMap<Character,Integer> strMap2 = new HashMap<>();

        for(int i = 0; i < str1.length(); i++)
        {
            Character ch = str1.charAt(i);
            if(strMap1.containsKey(ch))
            {
                Integer count = strMap1.get(ch);
                count++;
                strMap1.put(ch, count);
            }
            else
            {
                strMap1.put(ch, 1);
            }

        }

        for(Character ch : strMap1.keySet())
        {
            System.out.println(ch + " " + strMap1.get(ch));
        }

        return result;
    }


    public static void main(String[] args) {

        int[] arr = {10,20,30,30,40,50,50};
        getDuplicateElements(arr);
        int target = 30;
        int[] result = twoSum(arr,target);
        for(int x : result)
        {
            System.out.print(x + " ");
        }

        String str1 = "silent";
        String str2 = "listen";

        System.out.println(isAnagram(str1, str2));



       
    }
    
}
