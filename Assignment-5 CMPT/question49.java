//49) WAP to find out all the palindrome numbers between two entered numbers
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two in between you want to find Palindrome number");
        int a = sc.nextInt();
        int b = sc.nextInt();

        for(int i=a ; i<=b ; i++)
        {
            int temp = i;
            int rev = 0;
            while(temp!=0)
            {
                rev = rev*10 + temp%10;
                temp/=10;
            }
            if(rev == i)
                System.out.println("Palindrome Number : "+i);
            else
                System.out.println("Not a Palindrome Number : "+i);
        }
    }
}