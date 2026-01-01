//30. WAP to reverse 5 digit number
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any five digit number..");
        int num = sc.nextInt();

        int n = num;
        int count=0;
        int rev = 0;
        while(n>0)
        {
            count++;
            n = n/10;
        }
        for(int i=1; i<=count ; i++)
        {
            int rem = num%10;
            rev = rev*10 + rem; 
            num = num/10;
        }
        System.out.println("Revers digit : "+rev);
    }
}