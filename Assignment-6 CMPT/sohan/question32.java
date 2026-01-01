//30) 9	99	999	9999	  99999 …….
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the range of the sequence..");
        int n = sc.nextInt();
        long series=9l;
        int i;
        
        for(i=1 ; i<=n ; i++)
        {
            System.out.println(series);
            series = series*10+9;
        }
    }
}