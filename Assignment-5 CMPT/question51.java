//51) WAP to find out all the Armstrong numbers between two entered numbers
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two in between you want to find out all Armstrong number");
        int a = sc.nextInt();
        int b = sc.nextInt();

        for(int i=a ; i<=b ; i++)
        {
            int sum = 0;
            int temp = i;
            int temp1 = i;
            int count=0;
            while(temp1!=0)
            {
                temp1/=10;
                count++;
            }
            while(temp!=0)
            {
                int rem = temp%10;
                sum += Math.pow(rem,count);
                temp/=10;
            }
            if(sum==i)
                System.out.println("Number is Armstrong : "+i);
            else
                System.out.println("Number is not a Armstrong : "+i);
        }
    }
}