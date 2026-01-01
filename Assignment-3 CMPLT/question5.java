//5) Program to check whether entered character is a digit or not
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any Number..");
        char num = sc.next().charAt(0);

        if(num>=48&&num<=57)
            System.out.println("Given Input is Digit..");
        else
            System.out.println("Not a Digit");
    }
}