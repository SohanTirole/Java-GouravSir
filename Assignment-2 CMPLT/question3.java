//How many tiles whose length and breadth are 13 cm and 7 cm respectively are needed to cover a rectangular region whose length and breadth are 520 cm and 140 cm? 
class Test
{
    public static void main(String args[])
    {
        int lt = 13;
        int bt = 7;

        float Areat = lt*bt;

        int rl = 520;
        int rb = 140;

        float Arear = rl*rb;

        float tile = (float)(Arear/Areat);

        System.out.println("Total tile needed to Cover region : "+tile);        
    }
}