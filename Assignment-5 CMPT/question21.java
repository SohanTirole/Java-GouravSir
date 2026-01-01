//21) 1	8	27	64	125	…..
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please let us know the range of sequence..");
        int n = sc.nextInt();
        for(int i=1 ; i<=n ; i++)
        {
            int cube = i*i*i;
            System.out.println(cube);
        }
    }
}