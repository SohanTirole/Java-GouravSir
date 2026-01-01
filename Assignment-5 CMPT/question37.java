/*
37) WAP to check whether entered number is Armstrong or not
*/
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please Enter any Number");
        int num = sc.nextInt();
        int n = num; 
        int n1 = num;
        int count=0, sum=0, multi =0;

        while(n>0)
        {   
            n = n/10;
            count++;    
        }
         
        while(num>0)
        {
            int rem = num%10;
            multi=1;
            int i=1;
            while(i<=count)
            { 
                multi = multi*rem;
                i++;
            }
            sum = sum+multi;
            num = num/10;
        }

        if(sum==n1)
            System.out.println(n1+" : is Armstrong Number..");
        else
            System.out.println(n1+" : is not a Armstrong Number..");

    }

}