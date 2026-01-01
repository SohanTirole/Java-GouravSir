//32. WAP to round off 2 digit number
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any two digit number after decimal..");
        float num = sc.nextFloat();


        int num1 = (int)(num);
        float num2 = num;

        float temp = num2 - num1;
        System.out.println(temp);
        if(temp==0.50)
            num = (float)(num+0.50);
        else if(temp>0.50)
        {
            float round = (float)(1.0-temp);
            num = num + round;
        }
        else if(temp<0.50)
        {
            float round = (float)(0.50-temp);
            round = (float)(0.50 - round);
            num = num - round;
        }
        System.out.println("Value after round off : "+num);

    }
}