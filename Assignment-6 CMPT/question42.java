//42) WAP showing the concept of Selection sort (Ascending order | Descending order)
import java.util.Scanner;
class Test
{
    static void getData()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter the array element");
        for(int i=0 ; i<arr.length ; i++)
        {
            arr[i] = sc.nextInt();
        }
       
        
        for(int i=0 ; i<arr.length ; i++)
        {
            int min = i;
            for(int j=i+1 ; j<arr.length ; j++)
            {
                if(arr[min]>arr[j])
                    min = j;
            }
            int temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;
        }
        System.out.println("\n\nSorted Array");
        for(int i=0 ; i<arr.length ; i++)
        {
            System.out.println(arr[i]);
        }
    }
    public static void main(String args[])
    {
        getData();
    }
}