//28. Write a program that accepts 5 digit number and replace first and last digit.Ex : 45872 o/p: 25874
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any five digit number");
        int n = sc.nextInt();
        int num = n;
        int rev = 0;
        int rem = 0;
        int count = 0;

        while(num>0)
        {
            count++;
            num = num/10;
        }
        int mid = (int)((n/10)%1000);
        
        if(count==5)
        {
            for(int i=1 ; i <= 5 ; i++)
            {
                rem = n%10;
                if(i==1||i==5)
                {
                    if(i==5)
                    {    
                        mid = mid*10+rem;
                    }
                    else if(i==1)
                    {
                        mid = rem*1000+mid;
                    }
                        
                }
                n = n/10;
            } 
            System.out.println("After Replacing First and Last : "+mid);
        }
        else
        {
            System.out.println("Please enter five digit number..");
        }

    }
}