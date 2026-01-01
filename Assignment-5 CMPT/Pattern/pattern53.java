/*
55555
 4__4
  3_3
   22
    1
*/
class Test
{
    public static void main(String args[])
    {
        for(int i=5 ; i>0 ; i--)
        {
            for(int j=1 ; j<=i ; j++)
            {
                if(i==j||j==1||i==5)
                    System.out.print(i);
                else
                    System.out.print("_");
            }
            System.out.println();
            for(int j=1 ; j<=(6-i) ; j++)
            {
                System.out.print(" ");
            }
        
        }
    }
}