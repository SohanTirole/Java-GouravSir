
//28) WAP to check whether entered number is prime or not.
import java.util.Scanner;
class Test
{
    static boolean prime(int n) 
    {
        if (n <= 1) 
        {
            return false;
        }
        for (int x = 2; x * x <= n; x++) 
        {
            if (n % x == 0) 
            {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] a)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        if (prime(n)) 
        {
            System.out.println(n + " is prime.");
        } else {
            System.out.println(n + " not prime.");
        }
    }
}