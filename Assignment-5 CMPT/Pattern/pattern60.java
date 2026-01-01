/*
     X 
    X X 
   X__X
  X____X
 X X X X X
*/
class Test
{
    public static void main(String args[])
    {
        for(int i=1; i<=5 ; i++)
        {
            for(int j=1; j<=(5-i) ; j++)
            {
                System.out.print(" ");
            }
            for(int j=1 ; j<=i ; j++)
            {
                if(i==j||i==5||j==1)
                {
                    System.out.print("X");
                }
                else
                {
                    System.out.print("_");
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}