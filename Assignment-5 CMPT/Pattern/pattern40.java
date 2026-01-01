/*
*
**
****
*******
***********
*/
class Test
{
    public static void main(String args[])
    {
        int col=1, odd=1;
        for(int i=0 ; i<5 ; i++)
        {
            if(i>=3)
            {   
                col = col-odd;
                for(int j=1 ; j<=col ; j++)
                {
                    System.out.print("*");
                }
                odd=odd+2;
            }
            else
            {
                for(int j=1 ; j<=col ; j++)
                {
                    System.out.print("*");
                }
            }
            col = col+col;
            System.out.println();
        }
    }
}