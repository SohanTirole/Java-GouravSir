//22) 1	9	25	49	81	…..
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the range of sequence..");
        int n = sc.nextInt();
        System.out.println();
        for(int i=1; i<=n ; i++)
        {
            if(i%2!=0)
                System.out.println(i*i);
            else
                n++;
        }
    }
}