public class Defaultvalues {

    // Instance variables
    byte b;
    short s;
    int i;
    long l;
    float f;
    double d;
    char c;
    boolean bool;
    String str;

    public static void main(String[] args) {
        Defaultvalues obj = new Defaultvalues();
        System.out.println("Default value of byte: " + obj.b);
        System.out.println("Default value of short: " + obj.s);
        System.out.println("Default value of int: " + obj.i);
        System.out.println("Default value of long: " + obj.l);
        System.out.println("Default value of float: " + obj.f);
        System.out.println("Default value of double: " + obj.d);
        System.out.println("Default value of char: " + obj.c);
        System.out.println("Default value of boolean: " + obj.bool);
        System.out.println("Default value of String: " + obj.str);
    }
}