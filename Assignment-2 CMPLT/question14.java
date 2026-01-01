//14. The length of one of the diagonals of a field in the form of a quadrilateral is 46 m. The perpendicular distance of the other two vertices from the diagonal are 13 m and 10 m, find the area of the field.
class Test
{
    public static void main(String args[])
    {
        int b = 46;
        int l1 = 13;
        int l2 = 10;

        float area1 = (float)(1/2.0*b*l1);
        float area2 = (float)(1/2.0*b*l2);

        float fieldarea = area1 + area2;

        System.out.println("Area of field : "+fieldarea+" m^2");

    }
}