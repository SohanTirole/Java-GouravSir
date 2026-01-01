//43) Addition and Multiplication of two 2d array
import java.util.Scanner;
class Test
{
    static void getData(int[][] arrA, int[][] arrB)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("\nEnter the Element of I array");
        for(int i=0 ; i<arrA.length ; i++)
        {
            for(int j=0 ; j<arrA[0].length ; j++)
            {
                arrA[i][j] = sc.nextInt();    
            }
        }
        System.out.println("\nEnter the Element of II array");
        for(int i=0 ; i<arrB.length ; i++)
        {
            for(int j=0 ; j<arrB[0].length ; j++)
            {
                arrB[i][j] = sc.nextInt();    
            }
        }
        
    }
    static void add(int[][] arrA, int[][] arrB)
    {
        if(arrA.length!=arrB.length||arrA[0].length!=arrB[0].length)
            System.out.println("Matrix must have the same dimension for addition");
        else
        {
            int[][] add = new int[arrA.length][arrA[0].length];

            for(int i=0 ; i<arrA.length ; i++)
            {
                for(int j=0 ; j<arrA.length ; j++)
                {
                    add[i][j] = arrA[i][j] + arrB[i][j];
                }
            }
            System.out.println("\nAddition of two matrix");
            for(int i=0 ; i<arrA.length ; i++)
            {
                for(int j=0 ; j<arrA.length ; j++)
                {
                    System.out.print(add[i][j]+"\t");
                }
                System.out.println();
            }
            
        }
    }
    static void mul(int[][] arrA, int[][] arrB)
    {
        if(arrA[0].length!=arrB.length)
            System.out.println("Number of colom in the first matrix should be equal to no of row in the secon matrix");
        else
        {
            int[][] mul = new int[arrA.length][arrB[0].length];

            for(int i=0 ; i<arrA.length ; i++)
            {
                for(int j=0 ; j<arrB[0].length ; j++)
                {
                    for(int k=0 ; k<arrA[0].length ; k++ )
                    {
                        mul[i][j] = arrA[i][k]*arrB[k][j];
                    }
                }
            }
            System.out.println("\nMultiplicatioin of two matrix");
            for(int i=0 ; i<arrA.length ; i++)
            {
                for(int j=0 ; j<arrA.length ; j++)
                {
                    System.out.print(mul[i][j]+"\t");
                }
                System.out.println();
            }
            
        }
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the dimantion of 1st array");
        int rowA = sc.nextInt();
        int colA = sc.nextInt();
        System.out.println("Enter the dimantion of 2nd array");
        int rowB = sc.nextInt();
        int colB = sc.nextInt();

        int[][] arrA = new int[rowA][colA];
        int[][] arrB = new int[rowB][colB];
        getData(arrA, arrB);
        add(arrA, arrB);
        mul(arrA, arrB);
    }
}