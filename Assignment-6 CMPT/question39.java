//39) WAP to remove an element from a specific index
import java.util.Scanner;
class Test
{
    static void addElement(int[] arr)
    {
        System.out.println("Enter the Position and value");
        Scanner sc = new Scanner(System.in);
        System.out.print("Position : ");
        int pos = (sc.nextInt()-1);
        for(int i=pos ; i<arr.length-1 ; i++)
        {
            arr[i] = arr[i+1];
        }
        arr[arr.length-1]=0;
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array");
        int n = sc.nextInt();
        int arr[] = new int[n];

        for(int i=0 ; i<arr.length ; i++)
        {
            arr[i] = sc.nextInt();
        }
        
        addElement(arr);
        System.out.println("After Deletion of Element");
        for(int i=0 ; i<arr.length ; i++)
        {
            System.out.print(arr[i]+"  ");
        }

    }
}