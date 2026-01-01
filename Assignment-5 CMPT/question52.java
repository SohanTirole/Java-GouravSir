//52) WAP to print all the strong numbers between two entered numbers
import java.util.Scanner;

class Test 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter starting number: ");
        int start = sc.nextInt();
        System.out.print("Enter ending number: ");
        int end = sc.nextInt();

        System.out.println("Strong numbers between " + start + " and " + end + " are:");

       
        for (int num = start; num <= end; num++) 
        {
            int temp = num;
            int sum = 0;

            while (temp > 0) {
                int digit = temp % 10;

                int fact = 1;
                for (int i = 1; i <= digit; i++) {
                    fact *= i;
                }

                sum += fact;
                temp /= 10;
            }

            if (sum == num) {
                System.out.println(num + " ");
            }
        }
    }
}
