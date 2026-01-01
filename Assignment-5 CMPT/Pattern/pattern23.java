/*
a
bc
d f
g  j
klmno
*/
class Test
{
    public static void main(String args[])
    {
        char alpha = 96;
        for(int i=0; i<5 ; i++)
        {
            for(int j=0; j<=i ; j++)
            {
                alpha = (char)(alpha+1);
                if(i==j||i==4||j==0)
                    System.out.print(alpha);
                else
                    System.out.print(" ");
            }
            System.out.println();
        }
    }

}