//25) WAP to print table of a number.
import java.util.Scanner;
class Test
{
    static void Table(int n)
    {
        System.out.println("Table of : "+n);
        for(int i=1 ; i<=10 ; i++)
        {
            System.out.print((i*n)+"  ");
        }
        
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n..");
        int n = sc.nextInt();

        Table(n);
    }
}