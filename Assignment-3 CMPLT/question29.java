/*
29. Write a program to calculate gross salary and net salary. Accept basic salary from user,
TA(Travel Allowance) i.e 10% of basic salary, PF(Provident Fund) i.e 7.8% of basic , DA(Dearness Allowance) is 500, gs=basic+da+ta; ns=gs-pf;
*/
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please let us know your basic salary");
        int basic = sc.nextInt();
        
        float ta = (float)(basic*10/100.0);
        float pf = (float)(basic*7.8/100.0);
        float da = 500;


        float gs = (float)(basic+da+ta);
        float ns = gs-pf;

        System.out.println("If your basic Salary is : "+basic);
        System.out.println("Gross Salary : "+gs);
        System.out.println("Net Salary : "+ns);
        
    }
}