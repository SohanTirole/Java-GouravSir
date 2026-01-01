//27) 1	2	3	4	 Hello	6	7	8	9	Hello	11	12 ….
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please let us know the range of the sequence..");
        int n = sc.nextInt();
        for(int i=1; i<=n ; i++)
        {
            if(i%5==0)
                System.out.println("Hello");
            else
                System.out.println(i);
        }
    }
}