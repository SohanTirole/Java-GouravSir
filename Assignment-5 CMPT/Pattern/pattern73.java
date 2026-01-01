/*
5 5 5 5 5
 4 4 4 4
  3 3 3
   2 2
    1
*/
class Test
{
    public static void main(String args[])
    {
        int incrs=1;    
        for(int i=5 ; i>0 ; i--)
        {
            for(int j=1; j<=i ; j++)
            {
                System.out.print(i);
                System.out.print(" ");
            }
            System.out.println();
            for(int j=1 ; j<=incrs ; j++)
            {
                System.out.print(" ");
            }
            incrs++;
        }
    }
}