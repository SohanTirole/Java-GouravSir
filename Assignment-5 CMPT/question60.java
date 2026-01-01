//60) WAP to find out all the leap years between two entered years
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter statrting year : ");
        int syear = sc.nextInt();
        System.out.print("Enter ending year : ");
        int eyear = sc.nextInt();

        for(int year=syear ; year<=eyear ; year++)
        {
            if((year%4==0&&year%100!=0)||year%400==0)
                System.out.println(year+" is leap year");
            else
                System.out.println(year+" is not a leap year");
        }

    }
}