// Christian Dwamenah Opoku

/*
 * Purpose:
 * Sends jobs to servers in order:
 * first server, second server, third server, then back to first.
 */
public class RoundRobinDispatcher extends JobDispatcher {

    private int nextServer;

    public RoundRobinDispatcher(int k, boolean showViz) {
        super(k, showViz);
        nextServer = 0;
    }

    @Override
    public Server pickServer(Job j) {
        Server chosen = getServerList().get(nextServer);
        nextServer = (nextServer + 1) % getServerList().size();
        return chosen;
    }
}