//33. WAP to round off 3 digit number
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any three digit number after decimal..");
        float num = sc.nextFloat();


        int num1 = (int)(num);
        float num2 = num;

        float temp = num2 - num1;

        if(temp==0.500)
            num = (float)(num+0.500);
        else if(temp>0.50)
        {
            float round = (float)(1.0-temp);
            num = num + round;
        }
        else if(temp<0.50)
        {
            float round = (float)(0.500-temp);
            round = (float)(0.50 - round);
            num = num - round;
        }
        System.out.printf("Value after round off : %.3f",num);

    }
}