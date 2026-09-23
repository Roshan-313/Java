public class TypeMisMatchError 
{ 
    //static int age;
    public static void main(String[] args){
        int age = (int) 20.3;
        // age = 25;update because type mismatch error
        //The local variable age may not have been initialized
        System.out.println(age);
    }
    
}
