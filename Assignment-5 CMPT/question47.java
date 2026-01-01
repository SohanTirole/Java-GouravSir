//47) WAP to find out the factors of all the numbers between two entered numbers
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any two number in between you want to print Factorial..!");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("\nFactors of all number from "+a+" to "+b);
        for(int i=a ; i<=b ; i++)
        {
            System.out.print(i+" :");
            for(int j=1 ; j<i ; j++)
            {
                if(i%j==0)
                    System.out.print("\t"+j);
            } 
            System.out.println();
        }
    }
}