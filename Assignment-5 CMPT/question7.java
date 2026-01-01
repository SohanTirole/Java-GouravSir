/*7) WAP to check whether entered number is prime or not.*/
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int num, count;
        System.out.println("Enter a number");
        num = sc.nextInt();
        count = 0;
        for(int i=1 ; i<=num ; i++)
        {
            if(num%i == 0)
                count++;
        }
        if(count==2)
            System.out.println(num+" is a Prime number..");
        else
            System.out.println(num+" is not a Prime number..");
    }
}