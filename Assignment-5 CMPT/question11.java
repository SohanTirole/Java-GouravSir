/*11) WAP to print Odd numbers upto N.*/
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int num, i;

        System.out.println("Please Enter the number up to where you want to print Odd number");
        num = sc.nextInt();

        System.out.println();
        for(i=1 ; i<=num ; i++)
        {
            if(i%2!=0)
               System.out.println(i);
        }
    }

}
