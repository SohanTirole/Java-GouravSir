//10. Find the area of an isosceles right angled triangle of equal sides 15 cm each.
class Test
{
    public static void main(String... args)
    {
        int side = 15;

        //Area = (1/2) * side²

        System.out.printf("Area of Isosceles right angled triangle : %.2f cm^2",(((float)(side*side/2.0))));
    }
}