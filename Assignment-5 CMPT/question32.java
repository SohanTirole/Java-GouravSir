//32) WAP to print Alphabets in reversing order.
class Test
{
    public static void main(String args[])
    {
        char Alpha = 'Z';
        int i;
        for(i=1 ; i<=26 ;i++)
        {
            System.out.println(Alpha);
            Alpha = (char)(Alpha-1);
        }
        
    }
}