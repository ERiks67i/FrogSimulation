public class FrogSimulation
{
    private int goalDistance;
    private int maxHops;

    public FrogSimulation(int dist, int numHops)
    {
        goalDistance = dist;
        maxHops = numHops;
    }
    private int hopDistance()
    {
        int inches;
        int a = -5;
        int b = 16;
        inches = (a + (int) (Math.random() * b));
        return inches;
    }
    public boolean simulate()
    {
        int currentPosition = 0;
        for (int i = 0; i < maxHops; i++)
        {
            currentPosition += hopDistance();
            System.out.println(currentPosition);
            if (currentPosition >= goalDistance)
            {
                return true;
            }
            if (currentPosition < 0)
            {
                return false;
            }
        }
        return false;

    }
    public double runSimulations(int num)
    {
        int count = 0;
        for (int i = 0; i < num ; i++)
        {
            if (simulate())
            {
                count += 1;
            }
              else
            {
                count += 0;
            }
        }
        return count/ (double) num;
    }
}
