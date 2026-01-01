//8) WAP showing the concept of Bubble sort  (Ascending order | Descending order)
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of arry");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter array elements");
        for(int i=0 ; i<arr.length ; i++)
        {
            arr[i] = sc.nextInt();
        }

        System.out.println("Before Sorting Element of array");
        for(int i=0 ; i<arr.length ; i++)
        {
            System.out.print("\t"+arr[i]);
        }

        for(int i=0 ; i<arr.length-1 ; i++)
        {
            for(int j=i ; j<arr.length-1 ; j++)
            {
                if(arr[i]>arr[j+1])
                {
                    int temp = arr[i];
                    arr[i] = arr[j+1]; 
                    arr[j+1] = temp;
                }
            }
        }
        System.out.println("\n\nAfter Sorting Element of array with Bubble sort");
        for(int i=0 ; i<arr.length ; i++)
        {
            System.out.print("\t"+arr[i]);
        }
    }
}