/*9) WAP to print Even numbers upto N.*/
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        int n;
        System.out.println("Please let us know the number up to where you want to print enven number..");
        n = sc.nextInt();
        System.out.println();

        for(int i = 1 ; i<=n ; i++)
        {
            if(i%2==0)
                System.out.println(i);
            
        }
    }
}