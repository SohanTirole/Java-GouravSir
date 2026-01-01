//17) 1	2	2	4	8	32	…… n terms
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        long a,b,c,i,n;
        System.out.println("Please let us know the range of sequence..");
        n = sc.nextInt();
        a = 1;
        b = 2;
        for(i=1 ; i<=n ; i++)
        {
            if(i==1)
            {
                System.out.println(a);
            }
            else if(i==2)
            {
                System.out.println(b);
            }else
            {
                c = a*b;
                System.out.println(c);
                a = b;
                b = c;
            }

        }
    }

}