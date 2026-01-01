//46) WAP to print tables of all the numbers between two entered numbers
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any two number in between you want to print table..!");
        int a = sc.nextInt();
        int b = sc.nextInt();

        for(int i=a ; i<=b ; i++)
        {
            for(int j=1 ; j<=10 ; j++)
            {
                System.out.print(""+(i*j)+"\t");
            }
            System.out.println();
        }
    }
}