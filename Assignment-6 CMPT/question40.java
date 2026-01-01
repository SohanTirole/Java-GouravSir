//40) WAP to merge two arrays
import java.util.Scanner;
class Test{
    static int[] getData()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of first Array");
        int s = sc.nextInt();
        System.out.println("Enter the size of first Array");
        int s1 = sc.nextInt();

        int[] arr = new int[s];
        int[] arr1 = new int[s1];

        System.out.println("Enter the I Array Element");
        for(int i=0 ; i<arr.length ; i++)
        {
            arr[i] = sc.nextInt();
        }
         System.out.println("Enter the II Array Element");
        for(int i=0 ; i<arr1.length ; i++)
        {
            arr1[i] = sc.nextInt();
        }
        int[] arrmerg = new int[s1+s];
        //Merging of array
        int j=0;
        for(int i=0 ; i<arrmerg.length ; i++)
        {
            if(i>=0&&i<arr.length)
                arrmerg[i] = arr[i];
            else if(i>=arr.length&&i<arrmerg.length)
            {
                arrmerg[i] = arr1[j];
                j++;
            }
        }
        System.out.println();
        return arrmerg;
    }
    public static void main(String args[])
    {
        
        int[] arr = getData();


        System.out.println("Elements After Merging of Array");
        for(int i=0 ; i<arr.length ; i++)
        {
            System.out.print(arr[i]+"  ");
        }
    }
}