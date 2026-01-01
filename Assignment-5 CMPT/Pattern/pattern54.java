/*
ABCDE
 A__D
  A_C
   AB
    A
*/
class Test
{
    public static void main(String args[])
    {
        for(int i=5; i>0 ; i--)
        {
            char alpha = 65;
            for(int j=1 ; j<=i ; j++)
            {
                if(i==j||i==5||j==1)
                {
                    System.out.print(alpha);
                }
                else
                {
                    System.out.print("_");
                }
                alpha = (char)(alpha+1);
            }
            System.out.println();
            for(int j=1 ; j<=(6-i) ; j++)
            {
                System.out.print(" ");
            }
        }
    }
}