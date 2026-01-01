//4) Program to check whether entered character is an alphabet or not
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any character..");
        char alpha = sc.next().charAt(0);

        if(alpha>=65&&alpha<=90)
            System.out.println("Given Input is alphabet");
        else if(alpha>=97&&alpha<=122)
            System.out.println("Given Input is alphabet");
        else
            System.out.println("Not alphabet");
    }
}