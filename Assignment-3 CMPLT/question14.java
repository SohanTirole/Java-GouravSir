//14) Program to check whether first number is divisible by second or not
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any two number");
        float a = sc.nextInt();
        float b = sc.nextInt();

        if(a%b==0)
            System.out.println(a+" is divisible by "+b);
        else
            System.out.println(a+" is not divisible by "+b);

    }
}