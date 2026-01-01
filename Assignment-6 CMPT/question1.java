//1) WAP to take n number of elements of an array and find out the sum of first and last element of an array. 
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        if(args.length > 0)
        {
            int n = args.length;
            int arr[] = new int[n];

            System.out.println("Enter the Element of Array");
            for(int i=0 ; i<arr.length ; i++)
            {
                arr[i] = Integer.parseInt(args[i]);
            }
            int sum = arr[0]+arr[n-1];
            System.out.println("\nSum of first and last digit : "+sum);
        } 
        else 
        {
            System.out.println("No arguments provided.");
        }
       
        
    }
}