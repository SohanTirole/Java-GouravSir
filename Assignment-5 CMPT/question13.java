/*13) WAP to print alphabets in uppercase*/
 
class Test
{
    public static void main(String args[])
    {
         
        char Alpha;
        int i,j=0;
        for(i='A'; i<='Z' ; i++)
        {
            char res = (char)('A'+j);
            System.out.println(res);
            

            j++;
        }
    }
}