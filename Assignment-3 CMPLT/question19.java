//19) Program to take nationality as ‘I’ or ‘i’ for Indian from user, and if it is an Indian the take age from it and checks whether he or she is eligible to vote or not.
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter I/i if your Indian");
        char ch = sc.next().charAt(0);

        if(ch=='i'||ch=='I')
        {
            System.out.println("Please let us know your age");
            int age = sc.nextInt();

            if(age>=18)
                System.out.println("eligible for vote");
            else
                System.out.println("not eligible for vote");
        }
        else
            System.out.println("Not a Indian user");
    }
}