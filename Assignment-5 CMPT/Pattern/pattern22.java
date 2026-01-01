/*
A
AB
A C
A  D
ABCDE
*/
class Test
{
    public static void main(String args[])
    {
        
        for(int i=1 ; i<=5 ; i++)
        {
            for(int j=1 ; j<=i ; j++)
            {
                if(i==j||i==5||i==1||j==1)
                {
                    char alpha = 64;
                    alpha = (char)(alpha+j);
                    System.out.print(alpha);
                }
                else
                    System.out.print(" ");
            }
            System.out.println();
        }
    }
}