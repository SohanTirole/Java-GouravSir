/*
EEEEE
DDDD
CCC
BB
A
*/
class Test
{
    public static void main(String args[])
    {
        char alpha = 64;
        for(int i=5 ; i>0 ; i--)
        {
            for(int j=1 ; j<=i ; j++)
            {
                char result = (char)(alpha+j);
                System.out.print(result);
            }
            System.out.println();
        }
    }
}