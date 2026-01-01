//9) Program to check whether entered character is a digit or not and if yes, then replace it by *
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any Character..");
        char ch = sc.next().charAt(0);

        if(ch>=48&&ch<=57)
        {
            System.out.println("Yes..");
            ch = '*';
            System.out.println(ch);
        }
        else
            System.out.println("Entered Character is not a Digit..");
    }
}