/*
    1
   212
  32123
 4321234
543212345
*/
class Test
{
    public static void main(String args[])
    {
        for(int i=1 ; i<=5 ; i++)
        {
            if(i>=2)
            {
                for(int j=5 ; j>1 ; j--)
                {
                    if(j<=i)
                        System.out.print(j);
                    else
                        System.out.print(" ");
                }
            }
            else
            {
               for(int j=5 ; j>1 ; j--)
                {
                    System.out.print(" ");
                } 
            }
            for(int j=1 ; j<=i ; j++)
            {
                System.out.print(j);
            }
            System.out.println();
        }
    }
}