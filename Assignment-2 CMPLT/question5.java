//5.  If it costs 1600 rs. to fence a rectangular park of length 20 m at the rate of 25 rs. per m², find the breadth of the park and its perimeter. Also, find the area of the field.
class Test 
{
    public static void main(String args[])
    {
        float area = 1600/25;

        float b = area/20;
        float p =(float)(2*(20.0+b));

        System.out.println("Breadth of Rectangular Park : "+b);
        System.out.println("Perimeter of Rectangular Park : "+p);
    }
}