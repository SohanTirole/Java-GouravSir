/*12) WAP to print N natural numbers in reverse order*/
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int num,sum=0;
        System.out.println("Enter the range of natural number");
        num = sc.nextInt();
        System.out.println();
        for(int i=num ; i>0 ; i--)
        {
            System.out.println(i);
            sum = sum+i;
        }
    }
}