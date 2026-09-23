package PassByValue;

public class Name {
    
    static String getName(String name)
    {
        return name = "SAPRAM";
    }
    public  static  void main(String[] args)
    {
        String name = "ROSHAN";
        String result = getName(name);

        System.out.println(result);
    }
    
}
