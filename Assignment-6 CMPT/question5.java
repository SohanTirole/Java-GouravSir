//5) WAP to reverse individual elements of an array
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        if (args.length > 0) 
        {
            int n = args.length;
        int arr[] = new int[n];

        System.out.println("Enter the Element of Array");
        for(int i=0 ; i<arr.length ; i++)
        {
            arr[i] = Integer.parseInt(args[i]);
        } 
        System.out.println("\nBefore Reverse Array elements");
        for(int i=0 ; i<arr.length ; i++)
        {
            System.out.println(arr[i]);
        }
        
        System.out.println("Enter the the Index Position which you want to revers");
        int p1,p2;
        do{
            System.out.print("First Postion : ");
            p1=(sc.nextInt()-1);
            System.out.print("Second Postion : ");
            p2=(sc.nextInt()-1);
        }while(p1>=arr.length&&p1<=0&&p2>=arr.length&&p2<=0);

        int temp = arr[p1];
        arr[p1] = arr[p2];
        arr[p2] = temp;

        System.out.println("\nAfter Reverse Array elements");
        for(int i=0 ; i<arr.length ; i++)
        {
            System.out.println(arr[i]);
        }
        }
        else
        {
            System.out.println("No arguments provided.");
        }   
    }
}