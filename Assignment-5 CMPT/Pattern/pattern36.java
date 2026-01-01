/*
ABCDE
A  D
A C
AB
A
*/
class Test
{
    public static void main(String args[])
    {
        char alpha = 64;
        for(int i=1 ; i<=5 ; i++)
        {
            for(int j=1 ; j<=6-i; j++)
            {
                if(i==1||j==5||j==1||i==5||(i==2&&j==4)||(i==3&&j==3)||(i==4&&j==2))
                {
                    char res = (char)(alpha+j);
                    System.out.print(" "+res);
                }
                else
                    System.out.print("  ");
            }
            System.out.println();
        }
    }
}