//9) WAP to find out the largest(maximum) element from an array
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

        //FINDING LARGES ELEMENT
        int temp = arr[0];
        for(int i=1 ; i<arr.length ; i++)
        {
            if(temp<arr[i])
                temp = arr[i];
        }
        System.out.println("Largest Element in Array : "+temp);

    }
}
