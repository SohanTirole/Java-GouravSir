import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc  = new Scanner(System.in);
        int n,i;
        System.out.println("Please let us know which number's table you want : ");
        n = sc.nextInt();
        System.out.println();
        
        for(i=1 ; i<=10 ; i++)
        {
            System.out.println(i*n);
        }
    }
}