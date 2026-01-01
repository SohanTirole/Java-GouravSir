//3) Program to check whether entered character is in lowercase or not  
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any character..");
        char alpha = sc.next().charAt(0);

        if(alpha>=65&&alpha<=90)
            System.out.println("Not a Lower Case Character");
        else if(alpha>=97&&alpha<=122)
            System.out.println("Lowercase Case character");
        else
            System.out.println("Not alphabet");
    }
}