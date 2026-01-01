/*21)Program to get marks of 5 subjects from user and find out its grade using nested if else
Per>=75 && per<=100 Grade A
Per>=60 && per<75 Grade B
Per>=50 && per<60 Grade C
Per>=33 && per<50 Grade D
else Fail*/
import java.util.Scanner;
class Test 
{
    public static char calculateGrade(double percentage) 
    {
        if (percentage >= 75 && percentage <= 100) 
        {
            return 'A';
        }
        else 
        {
            if(percentage >= 60 && percentage < 75)
            {
                return 'B';
            }
            else 
            {
                if (percentage >= 50 && percentage < 60) 
                {
                    return 'C';
                }
                else 
                {
                    if (percentage >= 33 && percentage < 50) 
                    {
                        return 'D';
                    }
                    else 
                    {
                        return 'F'; 
                    }
                }
            }
        }
    }

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        double totalMarks = 0;
        int numberOfSubjects = 5;
        System.out.println("Enter marks for 5 subjects (out of 100 each):");

        for (int i = 1; i <= numberOfSubjects; i++)
        {
            System.out.print("Enter marks for subject " + i + ": ");
            double marks = sc.nextDouble();
            if (marks < 0 || marks > 100) 
            {
                System.out.println("Invalid marks entered. Marks should be between 0 and 100. Please re-enter.");
                i--;
                continue;
            }
            totalMarks += marks;
        }

        double percentage = (totalMarks / (numberOfSubjects * 100)) * 100;
        char grade = calculateGrade(percentage);

        System.out.println("\nTotal Marks: " + totalMarks);
        System.out.println("Percentage: " + String.format("%.2f", percentage) + "%");
        System.out.println("Grade: " + grade);
    }
}
