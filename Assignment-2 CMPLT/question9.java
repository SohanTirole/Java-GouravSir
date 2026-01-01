//9.  Find the area of an equilateral triangle, the length of whose sides is 12 cm.
class Test
{
    public static void main(String args[])
    {
        int a = 12;
        
        float area = (float)(Math.sqrt(3)*a*a/4);

        System.out.printf("Area of Equilateral Traingle : %.2f",area);

    }
}