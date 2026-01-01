//41) WAP to check whether entered array is a palindrome or not
import java.util.Scanner;
class Test
{
    static boolean palindrome()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of arr");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter arry element");
        for(int i=0 ; i<arr.length ; i++)
        {
            arr[i] = sc.nextInt();
        }
        
        int start = 0;
        int end = arr.length-1;

        while(start<end)
        {
            if(arr[start]!=arr[end])
                return false;
            start++;
            end--;
        }
        return true;
    }  
    public static void main(String args[])
    {
        System.out.println("Given array Palindrome : "+palindrome());
    }
}