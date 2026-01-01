/*
    A
   A B
  A B C
 A B C D
A B C D E  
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
            char alpha = 65; 
            for(int j=1 ; j<=i ; j++)
            {
                System.out.print(alpha);
                System.out.print(" ");
                alpha = (char)(alpha+1);
            }
            System.out.println();
        }
    }
}