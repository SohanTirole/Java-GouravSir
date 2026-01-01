//12) Java Program to Sort Names in an Alphabetical Order
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String array Size");
        int n  = sc.nextInt();
        String arr[] = new String[n];
        sc.nextLine();

        System.out.println("Enter array element");
        for(int i = 0 ; i<arr.length ; i++)
        {
            arr[i] = sc.nextLine();
        }

        for(int i = 0 ; i<arr.length-1 ; i++)
        {
            if(arr[i].compareTo(arr[i+1]))
            {
                
            }

        }

    }
}