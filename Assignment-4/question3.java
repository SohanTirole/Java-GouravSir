//3) WAP to check whether entered character is vowel or not
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {   
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any character");
        char ch = sc.next().toUpperCase().charAt(0);

         if(ch>=65&&ch<=90)
         {
            if(ch==65||ch==69||ch==73||ch==79||ch==85)
                System.out.println("Character is Wovel");
            else
                System.out.println("Character is Consonant");
         }
         else
            System.out.println("Invalid Input");
    }
}