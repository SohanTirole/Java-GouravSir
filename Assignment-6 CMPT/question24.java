//24) WAP to find out the sum of N natural number.
import java.util.Scanner;
class Test
{
    static void sum(int n)
    {
        int sum=0;
        for(int i=1 ; i<=n ; i++)
        {
            sum += i;
        }
        System.out.println("Sum of the first "+n+" natural number : "+sum);
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n..");
        int n = sc.nextInt();

        sum(n);
    }
}