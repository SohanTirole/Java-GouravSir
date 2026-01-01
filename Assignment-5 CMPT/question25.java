//25) 0	8	64	216	…………
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n,i;
        System.out.println("Please let us know the range of the Sequence..");
        n = sc.nextInt();
        for(i=0; i<n*2 ; i++)
        {
            if(i%2==0)
                System.out.println(i*i*i);
        }
    }
}
 