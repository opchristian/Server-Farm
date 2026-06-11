// Christian Dwamenah Opoku
// Purpose:
// Picks a random server for each incoming job.


import java.util.Random;

/*
 * Purpose:
 * Picks a random server for each incoming job.
 */
public class RandomDispatcher extends JobDispatcher {

    private Random rand;

    public RandomDispatcher(int k, boolean showViz) {
        super(k, showViz);
        rand = new Random();
    }

    @Override
    public Server pickServer(Job j) {
        int index = rand.nextInt(getServerList().size());
        return getServerList().get(index);
    }
}
    

