//13) Program to check whether entered number is divisible by 75 or not
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();

        if(n%75==0)
            System.out.println(n+" is divisible by 75");
        else
            System.out.println(n+" is not divisible by 75");
    }
}