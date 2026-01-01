//27) WAP to find out the factors of a number.
import java.util.Scanner;
class Test
{
    static void fact(int n)
    {
        System.out.print("Factors of "+n+"\n");
        for(int i=1 ; i<n ; i++)
        {
            if(n%i==0)
                System.out.print(i+"  ");
        }
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n..");
        int n = sc.nextInt();

        fact(n);
    }
}