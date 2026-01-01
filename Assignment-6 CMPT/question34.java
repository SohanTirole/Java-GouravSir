//34) WAP to print Alphabets in reversing order.
class Test
{
    static void seq()
    {
         char Alpha = 'Z';
        int i;
        for(i=1 ; i<=26 ;i++)
        {
            System.out.println(Alpha);
            Alpha = (char)(Alpha-1);
        }
    }
    public static void main(String args[])
    {
        seq();   
    }
}