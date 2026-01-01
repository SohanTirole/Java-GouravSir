/*
1
01
101
0101
10101
*/
class Test
{
    public static void main(String args[])
    { 
        int l = 1;
        for(int i=1 ; i<=5 ; i++)
        {
            
            for(int j=1 ; j<=i ; j++)
            {    
                if(l%2!=0)
                    System.out.print(l%2);
                else
                    System.out.print(l%2);
                l++;
            }
            System.out.println();
        }
    }
}