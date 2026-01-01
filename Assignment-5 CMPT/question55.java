//55) WAP to print factorial of all the numbers between two entered numbers
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any two number in between you want to print Factorial..!");
        int a = sc.nextInt();
        int b = sc.nextInt();

        for(int i=a ; i<=b ; i++)
        {
            long fact=1;
            for(int j=i ; j>0 ; j--)
            {
                fact = fact*j;
            }
            System.out.println("Factorial of "+i+" is : "+fact);
        }
    }
}