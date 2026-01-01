//15) Program to find out whether entered number lies in between 50 and 100 or not
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number..");
        int n = sc.nextInt();

        if(n>=50&&n<=100)
            System.out.println(n+" is lies in between 50 and 100");
        else
             System.out.println(n+" is not lies in between 50 and 100");
    }
}