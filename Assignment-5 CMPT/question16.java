//16) 1 	2	 4	 7	 11	 16 	…… n terms
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int till;
        System.out.println("Please let us know the range of the sequence..");
        till = sc.nextInt();
        int j=0,sequence=1;
        while(j<till)
        {     
            sequence = sequence+j;
            System.out.println(sequence);
            j++;
        }
    }
}