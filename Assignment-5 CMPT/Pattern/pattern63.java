/*
    A
   ABC
  ABCDE
 ABCDEEF
ABCDEFGHI
*/
class Test
{
    public static void main(String args[])
    {
        int incrs = 0;
         for(int i=1; i<=5 ; i++)
        {
            char alpha = 65;
            for(int j=1; j<=(5-i) ; j++)
            {
                System.out.print(" ");
            }
            for(int j=1; j<=(i+incrs) ; j++)
            {
                System.out.print(alpha);
                alpha = (char)(alpha+1);
            }
            incrs++;    
            System.out.println();
        }
    }
}