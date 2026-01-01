//42) WAP to convert binary number into decimal number
//1  2  4  8  16  32
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any binary number which you want to convert into decimal..");
        int binary = sc.nextInt();

        int decimal = 0;
        int base = 1;
        int temp = binary;

        while(temp!=0)
        {
            int rem = temp%10;
            decimal += rem*base;
            base *=2;
            temp /=10;
        }

        System.out.println("Binary : "+binary+"\nDecimal : "+decimal);
    
    }
}