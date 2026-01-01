/*
1
222
33333
4444444
555555555
*/
class Test
{
    public static void main(String args[])
    {
        int l = 1;
        for(int i=1 ; i<=10 ; i++)
        {
            if(i%2!=0)
            {
                for(int j=1 ; j<=i ; j++)
                {
                    System.out.print(l);
                }
                l++;
                 System.out.println();
            }
        }
    }
}