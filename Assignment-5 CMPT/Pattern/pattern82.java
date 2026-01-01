/*
   *
  *_* 
 *___* 
*_____*
 *___* 
  *_*
   *
*/
class Test
{
    public static void main(String arag[]){
        int incrs = 1;
        for(int i=1; i<=7 ; i++)
        {
            if(i%2!=0)
            {
                for(int j=1 ; j<=(4-incrs) ; j++)
                {
                    System.out.print(" ");
                }
                incrs++;
                for(int j=1 ; j<=i ; j++)
                {
                    if(i==j||j==1)
                        System.out.print("*");
                    else
                        System.out.print("_");
                }   
                System.out.println();
            }
        }
        incrs = 1;
        for(int i=5; i>0 ; i--)
        {
            if(i%2!=0)
            {
                for(int j=1 ; j<=incrs ; j++)
                {
                    System.out.print(" ");
                }
                incrs++;
                for(int j=1 ; j<=i ; j++)
                {
                   if(i==j||j==1)
                        System.out.print("*");
                    else
                        System.out.print("_");
                }   
                System.out.println();
            }
        }
    }
}