//1.	 The perimeter of a rectangle is 230 cm. If the length of the rectangle is 70 cm, find its breadth and area.
class Test
{
    public static void main(String args[])
    {
        int p = 230;
        int l = 70;
        System.out.println("If Perimeter of a rectangle is : "+p+"\nand lenth is : "+l);
        float w =(float)(p/2.0-l);
        System.out.println();   
        System.out.println("Then Breadth of the rectangle is : "+w);
    }
}