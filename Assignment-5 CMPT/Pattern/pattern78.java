/*
    1
   12
  123
 1234
  123
   12
    1
*/
class Test
{
    public static void main(String args[])
    {
        for(int i=1; i<=4 ; i++)
        {
            for(int j=4 ; j>i ; j--)
            {
                System.out.print(" ");
            }
            for(int j=1 ; j<=i ; j++)
            {
                System.out.print(j);
            }
            System.out.println();
        }
        for(int i=1; i<=4 ; i++)
        {
            for(int j=1 ; j<=i ; j++)
            {
                System.out.print(" ");
            }
            for(int j=1 ; j<=(4-i) ; j++)
            {
                System.out.print(j);
            }
            System.out.println();
        }
    }
}