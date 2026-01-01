/*
     1               
    101            
   10101         
  1010101           
 101010101   
10101010101
*/
class Test
{
    public static void main(String args[])
    {
        int incrs=1;
        for(int i=1 ; i<=11 ; i++)
        {
            if(i%2!=0)
            {
                for(int j=5 ; j>=incrs ; j--)
                {
                    System.out.print(" ");
                }
                incrs++;
                for(int j=1; j<=i ; j++)
                {
                    if(j%2==0)
                        System.out.print(0);
                    else
                        System.out.print(1);
                }
                System.out.println();
            }
        }
    }
}