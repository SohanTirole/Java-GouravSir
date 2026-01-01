//31. WAP to interchange second and last second digit of a 5 digit number
//Ex: 23123 O/p: 22133
class Test
{
    public static void main(String args[])
    {
        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.println("Enter any five digit number..");
        int n = sc.nextInt();
        int num = n;
        int num1 = n;
        int count=0;
        while(n>0)
        {
            count++;
            n = n/10;
        }
        int l = 10000;
        int rev = 0;
        int sec = 0 ;
        int fou = 0;
        for(int i = 1; i<=count ; i++)
        {
            if(i==2)
                fou = num1%10;
            else if(i==4)
                sec = num1%10;
            num1 = num1/10;
        }
        for(int i=1 ; i<=count ; i++)
        {
            float qua = num/l;
            num = num%l;
            l = l/10;
            
            if(i==2)
                rev = rev*10+fou;
            else if(i==4)
                rev = rev*10+sec;
            else
                rev = (int)(rev*10+qua);
            
        }
        System.out.println();
        System.out.println("Revers : "+rev);
    }
}
