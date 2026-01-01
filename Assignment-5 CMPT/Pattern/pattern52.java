/*
12345
 1__4
  1_3
   12
    1
*/
class Test
{
    public static void main(String args[])
    {
        for(int i=5 ; i>0 ; i--)
        {
            for(int j=1 ; j<=i ; j++)
            {
                System.out.print(j);
            }
            System.out.println();
            for(int j=1 ; j<=(6-i) ; j++)
            {
                System.out.print(" ");
            }
        }
    }
}