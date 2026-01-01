//4. Find the cost of tiling a rectangular plot of land 300 m long and 150 m wide at the rate of $6 per hundred square m. 
class Test
{
    public static void main(String args[])
    {
        int lp = 300;
        int wp = 150;

        float area = lp*wp;

        float cost = (float)(area*6);

        System.out.println("Cost of tiling a rectangular plot : "+cost);
    }
}