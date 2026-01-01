/*
A B C D E
 A B C D
  A B C
  A B 
   A
*/
class Test
{
    public static void main(String args[])
    {
        for(int i=1; i<=5 ; i++)
        {
            char alpha = 65;
            for(int j=1; j<=(6-i) ; j++)
            {
                System.out.print(alpha);
                alpha = (char)(alpha+1);
                System.out.print(" ");
            }
            System.out.println();
            for(int j=1 ; j<=i ; j++)
            {
                System.out.print(" ");
            }
        }
    }
}