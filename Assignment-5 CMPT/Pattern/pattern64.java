/*
    *
   *_*
  *___* 
 *_____* 
*********
*/
class Test
{
    public static void main(String args[])
    {
        int incrs = 0;
        for(int i=1; i<=5 ; i++)
        {
            for(int j=1 ; j<=(5-i) ; j++)
            {
                System.out.print(" ");
            }
            for(int j=1 ; j<=(i+incrs) ; j++)
            {
                if((i+incrs)==j||j==1||i==5)
                    System.out.print("*");
                else
                    System.out.print("_");
            }
            incrs++;
            System.out.println();
        }
    }
}