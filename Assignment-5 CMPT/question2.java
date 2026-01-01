/*
2) WAP to print N natural number.  
*/
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        int n,i;
        System.out.println("Please let us know the range of Natural number : ");
        n = sc.nextInt();
        
        for(i=1 ; i<=n ; i++)
        {
            System.out.println(i);
        }

    }
}