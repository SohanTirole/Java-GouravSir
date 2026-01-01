//22)Program to find out compound interest if principal is greater than or equals to 500 otherwise find out simple interest
import java.util.Scanner;
class Test
{
    static void interest(int p, float r, int t)
    {
        if(p>500)
        {
            float amt = (float)(p*(Math.pow((1+r/100.0),t)));
            System.out.println("Compaund Interest : "+(amt-p));
        }
        else
        {
            float amt = (float)(p*(1+r*t));
            System.out.println("Simple Interest : "+(amt-p));
        }
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter principal amount");
        int p = sc.nextInt();
        System.out.println("Enter rate of interes");
        float r = sc.nextFloat();
        System.out.println("Enter Time in year");
        int t = sc.nextInt();

        interest(p,r,t);
    }
}