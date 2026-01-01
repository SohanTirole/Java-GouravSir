//20)Program to check whether entered year is a leap year or not using nested if else
import java.util.Scanner;
class Test
{
    void leap(int year)
    {
        if(year%4==0)
        {
            if(year%100==0)
            {
                if(year%400==0)
                {
                    System.out.println("leap Year");
                }
                else
                    System.out.println("Not a leap Year");
            }
            else
                System.out.println("leap Year");
        }
        else
            System.out.println("Not a leap Year");
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Year..!");
        int year = sc.nextInt();

        new Test().leap(year);
    }
}