//15)-6	-3	0	3	6	9	……. n terms	 
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {  
        Scanner sc = new Scanner(System.in);
        System.out.println("Please let us know the plase of N th term of Sequence");
        int n = sc.nextInt();
        int i, seq = -6;
        for(i=1; i<=n ; i++)
        {
            System.out.println(seq);
            seq = seq+3;
        }
    }
}