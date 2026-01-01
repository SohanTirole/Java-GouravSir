//11. The base and height of a triangle are in the ratio 8 : 5 and its area is 320 m². Find the height and base of the triangle.
class Test
{
    static public void main(String... args)
    {
        int area = 320;
        float x = (float)Math.sqrt(area/(8*5.0/2));
        float b = 8*4;
        float h = 5*4;
        System.out.println("If the Base and Height is 8 : 5 ratio and area is 320 m^2 then \nBase is : "+b+"\nHeight : "+h);

    }
}