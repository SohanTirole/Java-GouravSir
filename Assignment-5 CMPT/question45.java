//45) WAP to find out the sum of first and last digit of a user entered number 
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter any digit");
        int num = sc.nextInt();
        int n = num;

        int count=0;
        while(n>0)
        {
            n= n/10;
            count++;
        }
         
        int first=0;
        int last = num%10;
        if(count==3)
        {
            first = num/100;
        }
        else if(count==4)
        {
            first = num/1000;
        }else if(count==5)
        {
            first = num/10000;
        }
        else if(count==6)
        {
            first = num/100000;
        }
        else if(count==7)
        {
            first = num/1000000;
        }
        else
            System.out.println("Please enter small digit");

        if(count>0)
        {
            System.out.println("First Digit : "+first);
            System.out.println("Last Digit : "+last);
            System.out.println("Sum is : "+(first+last));
        }
    }
}