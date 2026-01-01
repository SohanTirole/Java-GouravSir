//6.  Find the area of a triangle, sides of which are 10 cm and 9 cm and the perimeter 36 cm.
class Test
{
    public static void main(String args[])
    {
        int a = 10;
        int b = 9;
        int p = 36;

        float c = p-a-b;

        float s = (a+b+c)/2;
        float area = (float)(Math.sqrt(s*(s-a)*(s-b)*(s-c)));

        System.out.println("Area : "+area);
    }
}