/*
------
|\  /|
| \/ |
| /\ |
|/  \|
------
*/
class Test
{
    public static void main(String arag[])
    {
        for(int i=1 ; i<=4 ; i++)
        {
            for(int j=1 ; j<=5 ; j++)
            {
                if(i==j||j==1||i==1)
                    System.out.print("*");
                else    
                    System.out.print(" ");
            }
            for(int j=4 ; j>0 ; j--)
            {
                if(i==j||j==1||i==1)
                    System.out.print("*");
                else    
                    System.out.print(" ");
            }
            System.out.println();
        }
        for(int i=1 ; i<=4 ; i++)
        {
            for(int j=5 ; j>0 ; j--)
            {
                if(i==j||j==5||i==4)
                    System.out.print("*");
                else    
                    System.out.print(" ");
            }
            for(int j=2 ; j<=5 ; j++)
            {
                if(i==j||j==5||i==4)
                {
                    if(i==j&&j!=1)
                    {
                        System.out.print("*");
                    }
                    else if(i==4||j==5)
                        System.out.print("*");
                }
                else    
                    System.out.print(" ");
            }
            System.out.println();
        }
         
    }
}
 