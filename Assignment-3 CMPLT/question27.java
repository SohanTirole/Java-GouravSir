//27. Write a program that accepts 6 digit number and find out the sum of first and last digit
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any Six digit number");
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
        
        if(count==6)
        {
            for(int i=1 ; i <=6 ; i++)
            {
                rem = n%10;
                if(i==1||i==6)
                    sum = sum + rem;
                n = n/10;
            } 
            System.out.println("Sum is : "+sum);
        }
        else
        {
            System.out.println("Please enter Six digit number..");
        }

    }
}