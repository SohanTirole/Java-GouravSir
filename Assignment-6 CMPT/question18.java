//Program to find out greater number among three numbers using conditional operator
import java.util.Scanner;
class Test
{
    int greatest(int a, int b, int c)
    {
        return (a>b&&a>c ? a : (b>c&&b>a) ? b : c );
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        Test obj = new Test();
        System.out.println("Enter two number");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        System.out.println("Greatest Number : "+obj.greatest(a,b,c));
    }
}