//13) WAP to find out average of 5 numbers
import java.util.Scanner;
class Test
{
    float avg()
    {
        Scanner sc = new Scanner(System.in);
        int arr[] = new int[5];
        System.out.println("Enter any five number");
        for(int i=0; i<5 ; i++)
        {
            arr[i] = sc.nextInt();
        }
        int sum=0;
        for(int i=0; i<5 ; i++)
        {
            sum+=arr[i];
        }
        return (sum/5);
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        Test obj = new Test();

        System.out.println("Average is : "+obj.avg());
    }
}