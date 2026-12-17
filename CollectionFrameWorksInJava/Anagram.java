package CollectionFrameWorksInJava;

import java.util.HashMap;

public class Anagram 
{
    public static void main(String[] args)
    {
        String str1 = "silenttttt";
        String str2 = "listen";

        System.out.println(isAnagram(str1, str2));
    }

    public static boolean isAnagram(String str1, String str2)
    {
        boolean result = true; // assume positive case : find evidence for negative scenrio
        //null check ,length check
        //buid hashmap for str1 and str2
        HashMap<Character,Integer> strMap1 = new HashMap<>();
        //HashMap<Character,Integer> strMap2 = new HashMap<>();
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

        for(int i = 0; i < str2.length(); i++)
        {
            Character ch = str2.charAt(i);
            if(!strMap1.containsKey(ch))
            {
                result = false;
                break;
            }
            else
            {
                Integer count = strMap1.get(ch);
                count--;
                strMap1.put(ch, count);
            }
        }

        // check if all the keys have zero count
        if(result == true)
        {
            for(Character ch : strMap1.keySet())
            {
                Integer count = strMap1.get(ch);
                if(count != 0)
                {
                    result = false;
                    break;
                }
            }
        }

        return result;
    }


    
}
