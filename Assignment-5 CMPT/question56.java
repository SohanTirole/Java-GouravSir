//56) WAP to print all the prime numbers between two entered numbers
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter starting");
        int a = sc.nextInt();
        System.out.println("Enter ending");
        int b = sc.nextInt();

        for(int i=a ; i<=b ; i++)
        {
            int count = 0;
            for(int j=i ; j>0 ; j--)
            {
                if(i%j==0)
                    count++;
            }
            if(count==2)
                System.out.println(i);
        }
    }
}