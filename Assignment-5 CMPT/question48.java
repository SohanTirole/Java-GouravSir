//48) WAP to find out all the perfect numbers between two entered numbers
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two number in which you want to find out perfect number");
        int a = sc.nextInt();
        int b = sc.nextInt();
        sc.nextLine();

        for(int j=a ; j<=b ; j++)
        {
            int temp = j;
            int sum = 0;
            int i = 1;
            while(i<temp)
            {
                if(temp%i==0)
                    sum+=i;
                i++;
            }
            if(sum==temp)
                System.out.println("Perfect Number : "+temp);
            else
                System.out.println("Not a Perfect Number : "+temp);
        }
    }
}