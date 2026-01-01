/*
    5
   44
  333
 2222
11111
*/
class Test
{
    public static void main(String args[])
    {
        for(int i=5; i>0 ; i--)
        {
            for(int j=1; j<i ; j++)
            {
                System.out.print(" ");
            }
            for(int j=5 ; j>=i ; j--)
            {
                System.out.print(i);
            }
            System.out.println();
        }
    }
}