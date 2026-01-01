//12. Find the area of a right angled triangle whose hypotenuse is 13 cm and one of its sides containing the right angle is 12 cm. Find the length of the other side.
class Test
{
    public static void main(String args[])
    {
        int hyptns = 13;
        int height = 12;
        float base = (float)(Math.sqrt(hyptns*hyptns-height*height));

        float area = (float)(base*height/2.0);


        System.out.printf("Area of triangle : %.2f cm^2",area);

    }
}