/*
a
ab
abc
abcd
abcde
*/
class Test
{
    public static void main(String args[])
    { 
        for(int i=1 ; i<=5 ; i++)
        {
            
            for(int j=1 ; j<=i ; j++)
            {
                char alpha = (char)(96+j);
                System.out.print(alpha);           
            }
            System.out.println();
        }
    }
}