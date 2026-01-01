//26) *    #   *	#	*	#	*	#	*	…….
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please let us know the range of the sequence..");
        int n = sc.nextInt();
        for(int i=1; i<=n ; i++)
        {
            if(i%2==0)
                System.out.println("#");
            else
                System.out.println("*");
        }
    }
}