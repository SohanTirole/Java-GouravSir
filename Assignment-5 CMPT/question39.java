//39) WAP to count no. Of even and odd digits in a number
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any digit..");
        int num = sc.nextInt();
        int n = num,EvenSum=0,OddSum=0,rem;
        while(n>0)
        {
            rem = n%10;
            if(rem%2==0)
                EvenSum = EvenSum+rem;
            else
                OddSum = OddSum+rem;

            n = n/10;
        }
        System.out.println();
        System.out.println("Sum of all even number in given digit : "+EvenSum);
        System.out.println("Sum of all odd number in given digit : "+OddSum);
    }
}