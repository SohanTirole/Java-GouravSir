//37) WAP to reverse individual elements of an array
import java.util.Scanner;
class Test
{
    static void getData(int[] arr)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array element");
        for(int i=0 ; i<arr.length ; i++)
        {
            arr[i] = sc.nextInt();
        }
    }
    static void arrElemRevers(int[] arr)
    {
        for(int i=0 ; i<arr.length ; i++)
        {
            int rev = 0;
            int temp = arr[i];;
            while(temp!=0)
            {
                int rem = temp%10;
                rev = rev*10 + rem;
                temp = temp/10;
            }
            arr[i] = rev;
        }
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array");
        int n = sc.nextInt();
        int arr[] = new int[n];
        getData(arr);

        arrElemRevers(arr);
        
        System.out.println("After Array element revers");
        for(int i=0 ; i<arr.length ; i++)
        {
            System.out.print(arr[i]+"  ");
        }
    }
}