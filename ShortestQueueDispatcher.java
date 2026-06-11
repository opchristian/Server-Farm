// Christian Dwamenah Opoku

/*
 * Purpose:
 * Picks the server with the fewest jobs currently in its queue.
 */
public class ShortestQueueDispatcher extends JobDispatcher {

    public ShortestQueueDispatcher(int k, boolean showViz) {
        super(k, showViz);
    }

    @Override
    public Server pickServer(Job j) {
        Server bestServer = getServerList().get(0);

        for (int i = 1; i < getServerList().size(); i++) {
            Server current = getServerList().get(i);

            if (current.size() < bestServer.size()) {
                bestServer = current;
            }
        }

        return bestServer;
    }
}



