//3) WAP to take n number of elements of an array from user and find out the average of all the elements.
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        if (args.length > 0) 
        {
            Scanner sc = new Scanner(System.in);
            int n = args.length;
            int arr[] = new int[n];

            System.out.println("Enter the Element of Array");
            for(int i=0 ; i<arr.length ; i++)
            {
                arr[i] = Integer.parseInt(args[i]);
            }
            int sum=0;
            System.out.println("Average of All elements of Array");
            for(int i=0 ; i<arr.length ; i++)
            {
                sum += arr[i];
            }
            System.out.println("Average is : "+(sum/n));
        }
        else
        {
            System.out.println("No arguments provided.");
        }   
        
    }
}