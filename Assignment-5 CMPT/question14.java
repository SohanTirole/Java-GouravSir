//14) WAP to print alphabets in lowercase
class Test
{
    public static void main(String args[])
    {
        char alpha;
        int i,j=0;
        i = 'a';
        while(i<='z')
        {
            alpha =(char)('a'+j);
            System.out.println(alpha);
            i++;
            j++;
        }
    }

}