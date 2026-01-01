/*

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