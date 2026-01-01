/*38. Write a program to enter three subject marks (out of 100). Check if student is pass or Fail,only if he/she scores greater than 75 in each subject and the average of all three subject marks should also be greater than 80.*/
import java.util.Scanner; 
class Test
{
    public static void main(String[] args) 
    {
        Scanner inp=new Scanner(System.in);
        System.out.print("Enter marks of 1 subject : ");
        int mark1=inp.nextInt();
        System.out.print("Enter marks of 2 subject : ");
        int mark2=inp.nextInt();
        System.out.print("Enter marks of 3 subject : ");
        int mark3=inp.nextInt();
        float avg=(float)(mark1+mark2+mark3)/3.0f;
        System.out.println(avg);
        if(mark1>=75 && mark2>=75 && mark3>=75 && avg>=80)
        System.out.println("You are pass in exam");
        else
        System.out.println("You are fail in exam");
    }
}