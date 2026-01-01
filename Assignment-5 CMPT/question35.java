//35) WAP to reverse a number
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please Enter the digit");
        int digit = sc.nextInt();
        int OriginalDigit = digit;
        int reverse = 0;
        while(digit>0)
        {
            int reminder = digit%10;
            reverse = reverse*10+reminder;
            digit = digit/10;
        }
        System.out.println("Given Digit : "+OriginalDigit+"\nReverse Digit : "+reverse);
    }
}