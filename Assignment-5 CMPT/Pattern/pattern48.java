/*
    A
   AB
  A_C
 A__D
ABCDE
*/
class Test
{
    public static void main(String args[])
    {
        for(int i=1; i<=5 ; i++)
        {
            char alpha=65;
            for(int j=1 ; j<=(5-i) ; j++)
            {
                System.out.print(" ");
            }
            for(int j=1 ; j<=i ; j++)
            {
                if(i==j||i==5||j==1)
                {
                    System.out.print(alpha);
                    alpha = (char)(alpha+1);
                }
                else
                    System.out.print("_");
            }
            System.out.println();
        }
    }
}