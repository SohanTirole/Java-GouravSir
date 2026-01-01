/*8) WAP to print N even numbers.*/

import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        int n;
        System.out.println("Please let us know the range of enven number..");
        n = sc.nextInt();
        System.out.println();

        for(int i = 1 ; i<=n ; i++)
        {
            if(i%2==0)
                System.out.println(i);
            else
                n = n+1;
        }
    }
}