//19) 0	7	14	21	28	35	…..
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int i, n;
        System.out.println("Enter the range of the sequence..");
        n = sc.nextInt();
        for(i=0 ; i<n ; i++)
        {
            System.out.println(i*7);
        }
    }
}