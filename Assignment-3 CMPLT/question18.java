//18) Program to check whether entered year is a leap year or not using nested if else
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Year");
        int year = sc.nextInt();

        String res = year%4==0 ? (year%100==0 ? ( year%400==0 ? "Leap Year" : "Not a Leap Year" ) : "Leap Year") : "Not a Leap year";

        System.out.println("Year is "+res);
    }
}