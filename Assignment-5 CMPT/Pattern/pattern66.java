/*
    1
   1*1
  1***1
 1*****1
111111111
*/
class Test
{
    public static void main(String args[])
    {
         int incrs=0;
        for(int i=1; i<=5 ; i++)
        {
            for(int j=1 ; j<=(5-i) ; j++)
            {
                System.out.print(" ");
            }
            for(int j=1 ; j<=(incrs+i) ; j++)
            {
                if((i+incrs)==j||i==5||j==1)
                    System.out.print(1);
                else
                    System.out.print("*");
            }
            incrs++;
            System.out.println();
        }
    }
}