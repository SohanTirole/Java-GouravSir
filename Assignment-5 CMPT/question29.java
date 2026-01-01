//29) 1+11+111+1111+11111+…
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please let us know the range of the sequence..");
        int n = sc.nextInt();
        long series=1l,sum=0;
        for(int i=1; i<=n ; i++)
        {
            sum = sum+series;
            series = series*10+1;
        }
        System.out.println("Sum of the Sequence form 1 to till "+n+" term : "+sum);
    }
}