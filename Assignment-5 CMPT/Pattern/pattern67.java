/*
    A
   B B
  C   C
 D     D
EEEEEEEEE
*/
class Test
{
    public static void main(String args[])
    {
        int incrs=0;
        char alpha = 65;
        for(int i=1 ; i<=5 ; i++)
        {
            
            for(int j=1 ; j<=(5-i); j++)
            {
                System.out.print(" ");
            }
            for(int j=1; j<=(incrs+i) ; j++)
            {
                if((incrs+i)==j||j==1||i==5)
                    System.out.print(alpha);
                else
                    System.out.print(" ");
            }
            incrs++;
            alpha = (char)(alpha+1);
            System.out.println();
        }
    }
}