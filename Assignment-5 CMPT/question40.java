//40) WAP to find out LCM of a number
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any two number..");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        float multi = num1*num2;

        while(num2!=0)
        {
            int temp = num2;
            num2 = num1%num2;
            num1 = temp;
        }

        System.out.println("LCM is : "+(Math.abs(multi)/num1));
    }
}