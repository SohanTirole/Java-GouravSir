/*
55555
4  4
3 3
22
1

*/
class Test
{
    public static void main(String args[])
    {
        for(int i=5; i>0 ; i--)
        {
            for(int j=1 ; j<=i ; j++)
            {
                if(i==5||j==1||j==i)
                    System.out.print(" "+i);
                else
                    System.out.print("  ");
            }
            System.out.println();  
        }
    }
}