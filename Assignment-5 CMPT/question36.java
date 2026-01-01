//36) WAP to check whether entered number is palindrome or not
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
        if(OriginalDigit == reverse)
            System.out.println("Given Digit Number is Pallindrom Because its Revers value as same is Original value..\nGiven Digit : "+OriginalDigit+"\nReverse Digit : "+reverse);
        else
            System.out.println("Given Digit Number is not a Pallindrom Because its Revers value is not equal to Original value..\nGiven Digit : "+OriginalDigit+"\nReverse Digit : "+reverse);

    }
}