//2) Program to check whether entered character is in uppercase or not  
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any character..");
        char alpha = sc.next().charAt(0);

        if(alpha>=65&&alpha<=90)
            System.out.println("Upper Case Character..");
        else if(alpha>=97&&alpha<=122)
            System.out.println("Not an Upper Case Character");
        else
            System.out.println("Invalid Input..");
    }
}