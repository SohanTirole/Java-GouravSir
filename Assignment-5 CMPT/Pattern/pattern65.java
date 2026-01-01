/*
    1
   1 1
  1 2 1
 1 3 3 1
1 4 6 4 1
*/
class Test
{
    public static void main(String args[])
    {
        for(int i=1 ; i<=5 ; i++)
        {
            for(int j=1 ; j<=(5-i) ; j++)
            {
                System.out.print(" ");
            }
            for(int j=1 ; j<=i ; j++)
            {
                if(i==j||j==1)
                    System.out.print(1);
                else
                {
                    System.out.print(""+(i-j+1));
                }
                System.out.print(" ");
            }
            System.out.println();
        }
    }
}