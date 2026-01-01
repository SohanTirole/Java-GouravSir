//7) WAP showing the concept of Selection sort (Ascending order | Descending order)
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("Enter Array Element..");
        for(int i=0 ; i<arr.length ; i++)
        {
            arr[i] = sc.nextInt();
        }
        
        for(int i=0 ; i<arr.length-1 ; i++)
        {
            int min = i;
            for(int j=i+1 ; j<arr.length ; j++)
            {
                if(arr[min]>arr[j])
                    min=j;
            }
            int tem = arr[i];
            arr[i] = arr[min];
            arr[min]  = tem;
        }
        
        System.out.println("Array Element after Selection Sort");
        for(int i=0 ; i<arr.length ; i++)
        {
            System.out.println(arr[i]);
        }
    }
}
