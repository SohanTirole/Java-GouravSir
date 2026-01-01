//16) Program to find out greater number among three numbers and test for all possible equalities
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any three number");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if(a>b&&a>c)
        {
            System.out.println("A is greatest");
            if(a==b)
                System.out.println("B and C are equal");
        }
        else if(b>a&&b>c)
        {
            System.out.println("B is greatest");
            if(a==c)
                System.out.println(a)
        }
            
        else if(c>a&&c>b)
            System.out.println("C is greatest");
        

    }
}