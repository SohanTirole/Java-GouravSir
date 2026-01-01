//18) 1	+	1/2	+	1/3	+	1/4	+	1/5	….. n terms(find out sum)
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please let know the range of the sequence..");
        int n,i;
        float sum = 0;
        n = sc.nextInt();

        for(i=1; i<=n ; i++)
        {
            sum = sum + (1.0f/i);
        }
        System.out.println("Sum of Series from 1 to "+n+" is : "+sum);
    }

}