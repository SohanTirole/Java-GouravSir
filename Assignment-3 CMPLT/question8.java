//8) Program to check whether entered character is in lowercase or not and if yes, then convert it into uppercase
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any Character..");
        char ch = sc.next().charAt(0);

        if(ch>=97&&ch<=122)
        {
            System.out.println("Yes");
            ch = (char)(ch-32);
            System.out.println(ch);
        }
        else if(ch>=65&&ch<=90)
            System.out.println("Entered Character is not a Lower Case Character");
        else
            System.out.println("Invalid Input");
            

    }
}