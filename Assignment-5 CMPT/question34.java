//34) WAP to count number of digits
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please Enter the digit");
        int digit = sc.nextInt();
        int count = 0;
        while(digit>0)
        {
            digit = digit/10;
            count++;
        }
        System.out.println("Totol Numbers in a given digit : "+count);
    }
}