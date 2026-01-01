//19)Program to check whether entered year is a leap year or not
import java.util.Scanner;
class Test
{
    void leap(int year)
    {
        if((year%4==0&&year%100!=0)||year%400==0)
            System.out.println("Leap Year");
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