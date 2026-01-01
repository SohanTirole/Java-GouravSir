/*
***** *****
****   ****
***     ***
**       **
*         *
*         *
**       **
***     ***
****   ****
***** *****
*/
class Test
{
    public static void main(String args[])
    {
        int incrs=1; 
        for(int i=1 ; i<=5 ; i++)
        {
            for(int j=5 ; j>=i ; j--)
            {
                System.out.print("*");
            }
            for(int j=1 ; j<=incrs ; j++)
            {
                System.out.print(" ");
            }
            incrs++;
            incrs++;
            for(int j=5 ; j>=i ; j--)
            {
                System.out.print("*");
            }
            System.out.println();
        }
        int incrss=2;
        for(int i=1 ; i<=5 ; i++)
        {
            for(int j=1 ; j<=i ; j++)
            {
                System.out.print("*");
            }
            
            for(int j=11 ; j>incrss ; j-- )
            {
                System.out.print(" ");
            }
            incrss++;
            incrss++;
            for(int j=1 ; j<=i ; j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}