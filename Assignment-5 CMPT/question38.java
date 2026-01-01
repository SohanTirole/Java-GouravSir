//38) WAP to check whether entered number is strong or not
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any a number which you want to know strong or not..");
        int num = sc.nextInt();
        int n = num, rem, sum=0;
        while(n>0)
        {
            rem = n%10;
            int fact = 1;
            for(int i=1; i<=rem ; i++)
            {
                fact = i*fact;
            }
            sum = fact+sum;
            n = n/10;
        }
        System.out.println();
        System.out.println("Sum of the each digit of "+num+" is : "+sum);
        if(sum==num)
            System.out.println(num+" : is Number is Strong..");
        else
            System.out.println(num+" : is not Strong number..");
    }
}