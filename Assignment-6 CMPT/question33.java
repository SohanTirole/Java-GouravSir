//33) A	b	C	d	E	f	G	h	…… n terms 
class Test
{
    void sequence()
    {
        char Alpha = 'A';
        int i;
        for(i=1 ; i<=26 ;i++)
        {
            if(i%2!=0)
            {   
                System.out.println(Alpha);
                Alpha = (char) (Alpha+1+32);
            }
            else
            {
                System.out.println(Alpha);
                Alpha = (char)(Alpha+1-32);
            }
        }
    }
    public static void main(String args[])
    {
        new Test().sequence();   
    }
}