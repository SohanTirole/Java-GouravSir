//23) 0	4	16	36	64	….. 1 2 3 4 5 6 7 8
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the rnage of sequence..");
        int n = sc.nextInt();
        for(int i=0 ; i<=n-1 ; i++)
        {
            System.out.print(4*(i*i));
            System.out.println("\t "+(i+1));
        }
    }
}