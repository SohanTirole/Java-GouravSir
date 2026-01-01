//44) WAP to find out the sum of all the digits of a number
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter any digit");
        int n = sc.nextInt();
        sc.nextLine();

        int sum=0;
        while(n>0)
        {
            int rem= n%10;
            sum+=rem;
            n=n/10;
        }
        
        System.out.println("Sum is : "+sum);
    }
}