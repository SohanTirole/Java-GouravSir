//4) WAP to reverse all the elements of an array
class Test
{
    public static void main(String args[])
    {
        if (args.length > 0) 
        {
            int n = args.length;
            int arr[] = new int[n];

            System.out.println("Enter the Element of Array");
            for(int i=0 ; i<arr.length ; i++)
            {
                arr[i] = Integer.parseInt(args[i]);
            } 
            System.out.println("\nBefore Reverse Array elements");
            for(int i=0 ; i<arr.length ; i++)
            {
                System.out.println(arr[i]);
            }

            for(int i=0 ; i<(arr.length/2) ; i++)
            {
                int temp = arr[i];
                arr[i] = arr[arr.length-1-i];
                arr[arr.length-1-i] = temp;
                
            }
            
            System.out.println("\nAfter Reverse Array elements");
            for(int i=0 ; i<arr.length ; i++)
            {
                System.out.println(arr[i]);
            }
        }
        else
        {
            System.out.println("No arguments provided.");
        }   
    }
}