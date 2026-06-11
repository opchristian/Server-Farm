
// Christian Dwamenah Opoku

/*
 * Purpose:
 * Picks the server with the least remaining work in its queue.
 */
public class LeastWorkDispatcher extends JobDispatcher {

    public LeastWorkDispatcher(int k, boolean showViz) {
        super(k, showViz);
    }

    @Override
    public Server pickServer(Job j) {
        Server bestServer = getServerList().get(0);

        for (int i = 1; i < getServerList().size(); i++) {
            Server current = getServerList().get(i);

            if (current.remainingWorkInQueue() < bestServer.remainingWorkInQueue()) {
                bestServer = current;
            }
        }

        return bestServer;
    }
}