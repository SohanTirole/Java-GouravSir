/*3) WAP to find out the sum of N natural number.*/
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        int n,i,sum=0;
        System.out.println("Please let us know the range of Natural number : ");
        n = sc.nextInt();
        
        for(i=1 ; i<=n ; i++)
        {
             sum = i+sum;
        }
        System.out.println("Sum of Natural number from 1 to "+n+" : "+sum);


    }
}