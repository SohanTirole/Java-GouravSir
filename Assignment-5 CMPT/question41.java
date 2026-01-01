//41) WAP to find out HCF of a number
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two number");
        int a = sc.nextInt();
        int b = sc.nextInt();

        while(b!=0)
        {
            int temp = b;
            b = a%b;
            a = temp;
        }

        System.out.println("HCF is : "+a);
    }
}