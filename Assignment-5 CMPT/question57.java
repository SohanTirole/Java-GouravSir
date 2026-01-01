//57) WAP to convert decimal number into binary number without using array
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Decimal number");
        int decimal = sc.nextInt();
        int num = decimal;

        int binary=0;
        int base=1;
        while(num!=0)
        {
            int rem = num%2;
            binary = binary+rem*base;
            base *= 10;
            num /=2;
        }   
        System.out.println("Decimal : "+decimal);
        System.out.println("Binary : "+binary);
    }
}