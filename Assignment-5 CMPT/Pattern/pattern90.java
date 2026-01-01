/*
*           *
  *       *
    *   *
      *
    *   *
  *       *
*           *
*/
class Test
{
    public static void main(String args[])
    {
        int incrs=1;
        int incrss=1;
        for(int i=7 ; i>=0 ; i--)
        {
            if(i%2!=0)
            {
                for(int j=1 ; j<=i ; j++)
                {
                    if(i==j||j==1)
                        System.out.print("*");
                    else
                        System.out.print(" ");
                }
                System.out.println();
                for(int j=1 ; j<=incrs ; j++)
                {
                    System.out.print(" ");
                    if(incrs==4)
                        break;
                }
                incrs++;
            }
        }
        float incrsss=2;
        for(int i=3 ; i>0 ; i--)
        {
            for(int j=1 ; j<=3 ; j++)
            {
                if(i==j)
                    System.out.print("*");
                else if(j!=2&&j<i)
                    System.out.print(" ");
            }
            for(int j=1 ; j<=incrsss ; j++)
            {
                if(j==incrsss)
                    System.out.print("*");
                else
                    System.out.print(" ");   
            }
            incrsss=incrsss+2; 
            System.out.println();
        }
        
    }
}
