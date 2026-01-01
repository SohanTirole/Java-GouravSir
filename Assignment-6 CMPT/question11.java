//11) WAP showing the concept of Insertion sort
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter arry element");
        for(int i=0 ; i<arr.length ; i++)
        {
            arr[i] = sc.nextInt();
        }

        for(int i=1 ; i <arr.length ; i++)
        {
            int temp = arr[i];
            int j = i;
            while(j>0 && arr[j-1]>temp)
            {
                arr[j] = arr[j-1];
                j -= 1;
            }
            arr[j] = temp;
        }

        System.out.println("\nArry element after insertion sort");
        for(int i=0 ; i<arr.length ; i++)
        {
            System.out.print(""+arr[i]+"\t");
        }
    }
}
