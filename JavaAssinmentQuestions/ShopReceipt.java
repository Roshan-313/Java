package JavaAssinmentQuestions;



public class ShopReceipt 
{
    static void printReceiptLine(String customername , String itemname , 
        int quantity , double unitprice)
        {
            double up = quantity * unitprice;
            System.out.println(customername + "|" + itemname + "|" + quantity + " x " +
            "Rs" + unitprice+ " = "+ " Rs"+ up);
        }
        
    public  static void main(String[] args)
    {
        // printReceiptLine("Ravi" , "Sugar 1kg" , 
        // 2 , 48.00);

        printReceiptLine("Meena", "Milk 500ml", 3,
         27.50);
        
    }
    
}
