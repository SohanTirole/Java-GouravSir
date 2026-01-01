/*5) WAP to find out the factorial of a number.*/
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please let us know, which numbers factorial you want..");
        float num = sc.nextFloat();
        float fact = 1;
        for(int i=1; i<=num ; i++)
        {
            
            fact = i*fact;
        }
        System.out.println("Factorial of "+num+" is : "+fact);
    }
}
