//35) WAP to check whether entered number is perfect or not
import java.util.Scanner;
class Test
{
    static void seq()
    {
         Scanner sc = new Scanner(System.in);
        System.out.println("Enter the the which you want to know Perfect number or not..");
        int Num = sc.nextInt();
        int Sum = 0;
        for(int i=1; i<Num ; i++)
        {
            if(Num%i==0)
            {
                Sum = Sum + i;
            }
        }
        if(Sum == Num)
            System.out.println("Entered Number "+Num+" is perfect Number");
        else
            System.out.println("Entered Number"+Num+" is Not a Perfect Number");
    }
    public static void main(String args[])
    {
       seq();
    }
}