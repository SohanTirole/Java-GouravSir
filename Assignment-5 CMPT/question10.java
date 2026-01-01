/*10) WAP to print N odd numbers.*/
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int num, i;

        System.out.println("Please Enter the range up to where you want to print Odd number");
        num = sc.nextInt();

        System.out.println();
        for(i=1 ; i<=num ; i++)
        {
            if(i%2!=0)
            {
               System.out.println(i);
            }
            else
                num = num+1;
        }
    }

}
