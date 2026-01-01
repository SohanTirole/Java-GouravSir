/*
22) The project basically gives the user the option to ask if he is renting a car [Y or N]:
if Y is inputed, then it ask about C for Compact or F for Full-size,
if the user selects compact the project displays that the user has selected compact and
if the code displays fullsize the project displays that the user has selected fullsize.
Then it asks the user if they have a coupon or not by Y or N if the users answer Y for the coupon the price is 7% off on 456.56 for compact car.
If the user answers N the price is a normal 456.56. The fullsize normal price is 460.50 and the price with a coupon is 7% off on 460.50.
*/
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Are you renting a Car[ Y or N]");
        char ch = sc.next().charAt(0);
        
        if(ch=='y'||ch=='Y')
        {
            System.out.println("Whic type of car you renting 'C' for Compact or 'F' for Full-size");
            int chh = sc.next().charAt(0);
            if(chh=='c'||chh=='C')
            {
                System.out.println("User has selected compact");
            }
            else if(chh=='f'||chh=='F')
            {
                System.out.println("User has selected full-size");
            }
            System.out.println("Do you have any coupan");
            char coup = sc.next().charAt(0);

            float price = 1;
            if(coup=='y'||coup=='Y')
            {
                if(chh=='c'||chh=='C')
                {
                    price = (float)(456.56-(456.56*7/100));
                    System.out.println("Price after 7% discount : "+price);
                }
                else if(chh=='f'||chh=='F')
                {
                    price = (float)(460.50-(460.50*7/100));
                    System.out.println("Price after 7% discount : "+price);
                }
            }
            else
            {
                if(chh=='c'||chh=='C')
                    System.out.println("Price : 456.56");
                else if(chh=='f'||chh=='F')
                    System.out.println("Price : 460.50");
            }
        }
    }
}