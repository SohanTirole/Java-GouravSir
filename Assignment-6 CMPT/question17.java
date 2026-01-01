//17) Program to find out greater number between two numbers using conditional operator 
import java.util.Scanner;
class Test
{
    int greatest(int a, int b)
    {
        return (a>b ? a : b);
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        Test obj = new Test();
        System.out.println("Enter two number");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Greatest Number : "+obj.greatest(a,b));
    }
}