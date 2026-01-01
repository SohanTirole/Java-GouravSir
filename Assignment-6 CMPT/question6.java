//6) WAP to check whether entered array is a palindrome or not
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array..");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("Enter the Element of Array");
        for(int i=0 ; i<arr.length ; i++)
        {
            arr[i] = sc.nextInt();
        }
        System.out.println("\nEntered Array Elements");
        for(int i=0 ; i<arr.length ; i++)
        {
            System.out.println(arr[i]);
        }
        int count = 0;
        for(int i=0 ; i<arr.length/2 ; i++)
        {
            if(arr[i]!=arr[arr.length-1-i])
                count=0;
            else
                count++;
        }
        System.out.println("\n");
        if(count==arr.length/2)
            System.out.println("Given array is Pallindrom");
        else
            System.out.println("Given array is not Pallindrom");
    }
}