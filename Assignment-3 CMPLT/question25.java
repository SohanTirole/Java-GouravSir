//25. Write a program that accepts four digit number and find out the sum of all the individual digits
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any foue digit number");
        int n = sc.nextInt();
        int num = n;
        int sum = 0;
        int rem = 0;
        int count = 0;

        while(num>0)
        {
            count++;
            num = num/10;
        }
        
        if(count==4)
        {
            for(int i=1 ; i <=4 ; i++)
            {
                rem = n%10;
                sum = sum + rem;
                n = n/10;
            }
            System.out.println("Sum of : "+sum);
        }
        else
        {
            System.out.println("Please enter four digit number..");
        }

    }
}