/*6 WAP to find out the factors of a number.*/
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int num,i,count;
        count=0;
        System.out.println("Enter the number, which number's factors you want..");
        num = sc.nextInt();

        for(i=1 ; i<=num ; i++)
        {
            if(num%i == 0 )
                count++;
        }
        System.out.println("Total Factor of "+num+" : "+count);
    }
}
