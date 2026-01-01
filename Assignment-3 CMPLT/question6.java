//Program to check whether entered character is a $ or @ by its ascii value
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any Character..");
        char ch = sc.next().charAt(0);
        if(ch==36||ch==64)
            System.out.println("Enter character is "+ch);
        else
            System.out.println("Not a @ or $");

    }
}