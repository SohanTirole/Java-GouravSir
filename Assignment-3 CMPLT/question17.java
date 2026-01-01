//17) Program to check whether entered character falls in the category of special symbol or not
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any Character");
        char ch = sc.next().charAt(0);

        if(ch>=32&&ch<=47||ch>=58&&ch<=64||ch>=91&&ch<=96||ch>=123&&ch<=126)
            System.out.println("Special Character");
        else 
            System.out.println("Not a Special Charater");

    }
}