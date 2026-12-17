public class Demo {
    public static void main(String[] args){
        //System.out.println("Algo");
        int num1 = -10;
        int num2 = 20; 
        int num3 = -110;
        if(num1 < num2 && num1 < num3)
        {
            System.out.print(num1 + " ");
            if(num2 < num3){
                System.out.println(num2 + " " + num3);
            }
            else
            {
                System.out.println(num3 + " " + num2);
            }

        }
        else if (num2 < num1 && num2 < num3) {
            System.out.print(num2 + " "); 
            if(num1 < num3)
                {
                    
                    System.out.println(num1 + " " + num3);
                }
            else
                {
                    System.out.println(num3 + " " + num1);
                }    
        }
        else
        {
            System.out.print(num3 + " ");
            if(num1 < num2)
            {
                System.out.println(num1 + " " + num2);
            }
            else
            {
                System.out.println(num2 + " " + num1);
            }
        }
    }
}
