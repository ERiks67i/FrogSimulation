public class FrogSimulation
{
    private int goalDistance;
    private int maxHops;

    public FrogSimulation(int dist, int numHops)
    {
        goalDistance = dist;
        maxHops = numHops;
    }
    private int hopDistance(int a , int b)
    {
        int inches;
        a = -5;
        b = 16;
        inches = (a + (int) (Math.random() * b));
        return inches;

    }

}
