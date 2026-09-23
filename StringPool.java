public class StringPool 
{
    public static void main(String[] args)
    {
        System.out.println("Scenario 1 : Both String Literals");
        String s1 = new String ("Saturday");
        String s2 = new String ("Saturday");
        System.out.println(s1 == s2);
        System.out.println(s1.equals(s2));

        System.out.println("Scenario 2 : Both Using new");
        String s3 = new String ("Saturday");
        String s4 = new String ("Sunday");

        System.out.println(s3 == s4);
        System.out.println(s3.equals(s4));

        System.out.println("Scenario 3 : Literals vs New");
        String s5 =  ("Saturday");
        String s6 = new String ("Saturday");

        System.out.println(s5 == s6);
        System.out.println(s5.equals(s6));

        

    }
    
}
