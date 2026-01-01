import java.util.Scanner;
class Test 
{
        public static void main(String[] args) 
        {
        Scanner inp=new Scanner(System.in);
        double a,b,c;
        double root1,root2;
        System.out.println("Enter the coffiecent of quadratic equation");
        System.out.print("Enter a: ");
        a=inp.nextDouble();
        System.out.print("Enter b: ");
        b=inp.nextDouble();
        System.out.print("Enter c: ");
        c=inp.nextDouble();
        double dis= b*b-4*a*c;
        if(dis>0){
             root1 = (-b + Math.sqrt(dis)) / (2 * a);
            root2 = (-b - Math.sqrt(dis)) / (2 * a);
            System.out.println("The roots are real and distinct");
            System.out.printf("\nRoot 1 : %.2f",root1);
            System.out.printf("\nRoot 2 : %.2f",root2);
        }else if(dis==0){
            root1=root2=-b/(2*a);
            System.out.println("The roots are real and equal");
            System.out.printf("\nRoot : %.2f",root1);
        }else{
            double real = -b / (2 * a);
            double img = Math.sqrt(-dis)/(2*a);
            System.out.println("The roots are complex and distinct:");
            System.out.printf("\nRoot 1 :  %.2f %.2f",real,img);
            System.out.printf("\nRoot 2 :  %.2f %.2f",real,img);
        }
        
    }
}