//13. The area of a right triangle is 184 cm² and one of its legs is 16 cm long. Find the length of other leg.
class Test
{
    public static void main(String args[])
    {
        int area = 184;
        int b = 16;

        float h = (float)(area/(b/2.0));

        System.out.printf("If The area of a right triangle is 184 cm² and one of its legs is 16 cm long\nThe the Length of other leg is : %.2f cm",h);
    }
}