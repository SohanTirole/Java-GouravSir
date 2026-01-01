//8. Find the base of a triangle whose altitude is 20 cm and area is 0.8 m².
class Test
{
    public static void main(String args[])
    {
        int h = 20;
        float area = (float)(0.8*10000);

        float b = (float)(2*area/h);

        System.out.println("Base of given triangle : "+b+" cm");
    }
}