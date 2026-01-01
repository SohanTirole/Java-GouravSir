/*
123456789
 1     7
  1   5
   1 3
    1
*/
class Test
{
    public static void main(String args[])
    {
        int incrs=1;
        for(int i=9 ; i>0 ; i--)
        {
           if(i%2!=0)
           {
                for(int j=1; j<=i ; j++)
                {
                    if(j==i||i==9n||j==1)
                        System.out.print(j);
                    else
                        System.out.print(" ");
                }
                System.out.println();
                for(int j=1 ; j<=incrs ; j++)
                {
                    System.out.print(" ");
                }
                incrs++;
           }
        }
    }
}