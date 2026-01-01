/*
    1
    2
    3
    4
123454321
    4
    3
    2
    1
*/
class Test
{
    public static void main(String args[])
    {
        for(int i=1 ; i<=5 ;i++)
        {
            if(i<=4)
            {
                for(int j=1 ; j<=4 ; j++)
                {
                    System.out.print(" ");
                }
            }
            for(int j=1 ; j<=i ; j++)
            {
                if(i==j||i==5)
                    System.out.print(j);   
            }
            for(int j=4 ; j>0 ; j--)
            {
                if(i==5)
                    System.out.print(j); 
            }
            System.out.println();
        }
        for(int i=4 ; i>0 ;i--)
        {
            if(i<=4)
            {
                for(int j=1 ; j<=4 ; j++)
                {
                    System.out.print(" ");
                }
                System.out.print(i);
            }
            System.out.println();
        }
    }
}