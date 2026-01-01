//26) WAP to find out the factorial of a number
import java.util.Scanner;
class Test
{
    static void fact(int n)
    {
        int fact=1;
        for(int i=1 ; i<=n ; i++)
        {
            fact *= i;
        }
        System.out.println("Factorial of : "+fact);
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n..");
        int n = sc.nextInt();

        fact(n);
    }
}