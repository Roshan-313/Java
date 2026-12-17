package strings;

public class StringBuilderBuffer 
{
    public static void main(String[] args)
    {
        append();
        demoInsert();
        demoDelete();
        demoReplace();
        demoReverse();
        demoCapacity();
        demoEnsureCapacity();
        demoSetCharAt();
        demoSetLength();
        demoSubString();
        demoAppendBuffer();
        demoReverseBuffer();

    }

    //1)append()
    //add text at the end
    public static void append()
    {
        StringBuilder sb = new StringBuilder("Java");
        sb.append("programming");
        System.out.println(sb);
        System.out.println();
    }

    //2) insert() -- insert text at specified index
    public static void demoInsert()
    {
        StringBuilder sb = new StringBuilder("Java");

        sb.insert(1, "a");
        System.out.println(sb);
        System.out.println();
    }
    
    //3) delete() -- delete char from begin to end-1
     public static void demoDelete()
    {
        StringBuilder sb = new StringBuilder("Java");

        sb.delete(0,4);
        System.out.println(sb);
        System.out.println();

    }

    //4)replace() -- repalce
     public static void demoReplace()
    {
        StringBuilder sb = new StringBuilder("Java");

        sb.replace(0, 4,"Python");
        System.out.println(sb);
        System.out.println();
    }

    //5)reverse()
     public static void demoReverse()
    {
        StringBuilder sb = new StringBuilder("Java");

        sb.reverse();
        System.out.println(sb);
        System.out.println();
    }

    //6)capacity()
     public static void demoCapacity()
    {
        StringBuilder sb = new StringBuilder("Java");

        System.out.println("Capacity:"+sb.capacity());
        System.out.println();
    }

    //ensurecapacity()
    public static void demoEnsureCapacity()
    {
        StringBuilder sb = new StringBuilder();
        sb.ensureCapacity(50);
        System.out.println("Ensure Capacity:"+sb.capacity());
        System.out.println();
    }

    //8) setcharAt()
    public static void demoSetCharAt()
    {
        StringBuilder sb = new StringBuilder("Java");
        sb.setCharAt(0, 'k');
        System.out.println(sb);
        System.out.println();
    }

    //9) setlength()
    public static void demoSetLength()
    {
        StringBuilder sb = new StringBuilder("Programming");
        sb.setLength(7);
        System.out.println(sb);
        System.out.println();
    }

    //10) subString()
    public static void demoSubString()
    {
        StringBuilder sb = new StringBuilder("Java");
        sb.substring(0);
        System.out.println(sb);
        System.out.println();
    }
    //11) toString()
    public static void demoToString()
    {
        StringBuilder sb = new StringBuilder("Java");
        sb.toString();
        System.out.println(sb);
        System.out.println();
    }

    //Methods for String Buffer
    //1) append()
    public static void demoAppendBuffer()
    {
        StringBuffer sb = new StringBuffer("Java");
        sb.append("Programming");
        System.out.println(sb);
        System.out.println();

    }
    //2) reverse()
    public static void demoReverseBuffer()
    {
        StringBuffer sb = new StringBuffer("Programming");
        sb.reverse();
        System.out.println(sb);
    }

}
