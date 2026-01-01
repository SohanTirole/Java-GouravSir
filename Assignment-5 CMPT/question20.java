//20) 1,	4,	9,	16,	25	…..
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the range of the given Sequence...");
        int n = sc.nextInt();
        int sum = 0;
        for(int i =1 ; i<=n ; i++)
        {
            if(i%2!=0)
            {
                sum = sum + i;
                System.out.println(sum);
            }
            else
            {
                n = n+1;
            }
        }
    }
}