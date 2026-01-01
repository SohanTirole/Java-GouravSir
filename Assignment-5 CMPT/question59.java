//59) WAP to print Square, Cube and Square Root of all numbers from 1 to N
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter ending :");
        int n = sc.nextInt();
        for(int i=1 ; i<=n ; i++)
        {
            System.out.println("Square of "+i+"      : "+Math.pow(i,2));
            System.out.println("Cube of "+i+"        : "+Math.pow(i,3));
            System.out.println("Square root of "+i+" : "+Math.sqrt(i));
            System.out.println();
        }
    }
}