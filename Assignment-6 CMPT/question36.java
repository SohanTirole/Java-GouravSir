//36) WAP to reverse all the elements of an array
import java.util.Scanner;
class Test
{
    static void seq(int[] arr)
    {
        for(int i=0 ; i<(arr.length/2) ; i++)
        {
            int temp = arr[i];
            arr[i] = arr[arr.length-1-i];
            arr[arr.length-1-i] = temp;
        }
        System.out.println("\nAfter reversing the array element");
        for(int i=0 ; i<arr.length ; i++)
        {
            System.out.print(arr[i]+"  ");
        }
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int arr[] = new int[5];
        System.out.println("Enter the element of arry");
        for(int i=0 ; i<arr.length ; i++)
        {
            arr[i] = sc.nextInt();
        }
        seq(arr);
    }
}