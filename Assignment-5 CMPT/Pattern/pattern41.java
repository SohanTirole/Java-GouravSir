/*
A
BCD
EFGHI
JKLMNOP
*/
class Test
{
    public static void main(String args[])
    {
        char alpha=65;
        int incrs=1;
        for(int i=1 ; i<=4  ; i++)
        {
            for(int j=1; j<=incrs; j++)
            {
                System.out.print(" "+alpha);
                alpha = (char)(alpha+1);
            }
            incrs++;
            incrs++;
            System.out.println();
        }
    }
}