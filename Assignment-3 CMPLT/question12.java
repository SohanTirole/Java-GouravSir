//12) Program to find out whether entered number is +ive or -ive
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();

        String res = n>=0 ? "Positive" : ( n<0 ? "Negative" : "Invalid");

        System.out.println("Entered number is "+res);
    }
}