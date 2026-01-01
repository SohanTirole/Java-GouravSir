//35. WAP to find out the sum of individual digits of a 4 digit number and if sum is more than 9 then again find out the sum of digits.   
import java.util.Scanner; 
class Test
{
    static int sum(int num)
    {
        int sum=0;
        do{
            num = sum+num;
           while(num!=0)
           {
                sum+=num%10;
                num/=10;
            }
        }while(sum>9);
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter 4 digit number : ");
        int num=sc .nextInt();
        int n = num;
        int count=0;
        while(n>0)
        {
            n=n/10;
            count++;
        }
        if(count>4)
            System.out.println("Invalid Input, try again..");
        else
        {
            ystem.out.println("Valid Input");
            System.out.println("Sum is : "+sum(num));
        }      
    }
}