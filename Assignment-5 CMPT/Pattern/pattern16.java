/*
a
bc
def
ghij
klmno
*/
class Test
{
    public static void main(String args[])
    { 
        int l=1;
        for(int i=1 ; i<=5 ; i++)
        {
            
            for(int j=1 ; j<=i ; j++)
            {
                char alpha = (char)(96+l);
                System.out.print(alpha); 
                l++;          
            }
            System.out.println();
        }
    }
}