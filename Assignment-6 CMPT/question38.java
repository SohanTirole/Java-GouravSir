//38) WAP to insert an element at specific index in an array
import java.util.Scanner;
class Test
{
    static void addElement(int[] arr)
    {
        System.out.println("Enter the Position and value");
        Scanner sc = new Scanner(System.in);
        System.out.print("Position : ");
        int pos = (sc.nextInt()-1);
        System.out.print("Value : ");
        int val = sc.nextInt(); 
        for(int i=pos ; i<arr.length ; i++)
        {
            int temp = arr[i];
            arr[i] = val;
            val = temp;
        }
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array");
        int n = sc.nextInt();
        int arr[] = new int[n+1];

        for(int i=0 ; i<arr.length-1 ; i++)
        {
            arr[i] = sc.nextInt();
        }
        
        addElement(arr);
        System.out.println("After Inserting new Element");
        for(int i=0 ; i<arr.length ; i++)
        {
            System.out.print(arr[i]+"  ");
        }

    }
}