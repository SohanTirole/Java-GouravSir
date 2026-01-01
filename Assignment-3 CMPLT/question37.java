/*37. Write a program for generating electricity Bill. Accept last month unit and current monthunit from user, then calculate and print bill amount according to following condition
For units
0-100 charges 2 rs/unit
101-200 charges 3rs/unit
201-300 4rs/unit
>300 charges 5rs/unit
*/
import java.util.Scanner; 
class Test
{
    public static void main(String[] args) 
    {
        Scanner inp=new Scanner(System.in);
        System.out.print("Enter Bijli bill unit : ");
        int unit=inp.nextInt();
        int amount=0;
        if(unit>300){  
            amount+=(unit-300)*5;
            unit=300;
        }
        if(unit>200 && unit<=300){  
            amount+=(unit-200)*4;
            unit=200;
        }
        if(unit >100 && unit <=200){
            amount+=(unit-100)*3;
            unit=100;
        }
        amount+=unit*2;
        System.out.println("Total amount : "+amount);
    }
}
