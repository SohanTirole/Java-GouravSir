//The area of a rectangle is 96 cm². If the breadth of the rectangle is 8 cm, find its length and perimeter. 
class Test
{
    public static void main(String args[])
    {
        int area = 96;
        int b = 8 ; 
        float l, p;

        l = (float)(area/b);

        p = (float)(2*(l+b));

        System.out.println("If the Area of rectangle is "+area+" and breadth is "+b);
        System.out.println("Then perimeter is "+p+" and length is "+l);
    }
}