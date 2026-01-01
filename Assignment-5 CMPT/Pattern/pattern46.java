/*
    A
   AB
  ABC
 ABCD
ABCDE
*/
class Test
{
    public static void main(String args[])
    {
        
        for(int i=1; i<=5 ; i++)
        {
            char alpha = 65;
            for(int j=5 ; j>i ; j--)
            {
                System.out.print(" ");
            }
            for(int j=1 ; j<=i ; j++)
            {
                System.out.print(alpha);
                alpha = (char)(alpha+1);
            }
            System.out.println();
        }
    }
}