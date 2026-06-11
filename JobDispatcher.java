// Christian Dwamenah Opoku

import java.util.ArrayList;
import java.awt.Graphics;
import java.awt.Color;

/*
 * Purpose:
 * This abstract class manages a group of servers.
 * It keeps track of system time, all jobs handled, and the visualization.
 * Each subclass decides which server should receive a new job.
 */
public abstract class JobDispatcher {

    // list of all servers in the simulation
    private ArrayList<Server> serverList;

    // current system time
    private double time;

    // stores all jobs that have been handled
    private LinkedList<Job> jobsHandled;

    // visualization object
    private ServerFarmViz viz;

    /*
     * Creates a dispatcher with k servers.
     * All servers start empty, and time starts at 0.
     */
    public JobDispatcher(int k, boolean showViz) {
        serverList = new ArrayList<Server>();
        for (int i = 0; i < k; i++) {
            serverList.add(new Server());
        }

        time = 0.0;
        jobsHandled = new LinkedList<Job>();
        viz = new ServerFarmViz(this, showViz);
    }

    /*
     * Returns the current system time.
     */
    public double getTime() {
        return time;
    }

    /*
     * Returns the list of servers.
     */
    public ArrayList<Server> getServerList() {
        return serverList;
    }

    /*
     * Advances all servers forward to the given time.
     * Each server processes jobs up to that time.
     */
    public void advanceTimeTo(double time) {
        this.time = time;

        for (int i = 0; i < serverList.size(); i++) {
            serverList.get(i).processTo(time);
        }
    }

    /*
     * Handles a newly arriving job.
     * Steps:
     * 1. store the job in jobsHandled
     * 2. advance all servers to the job's arrival time
     * 3. repaint the visualization
     * 4. choose a server using pickServer
     * 5. add the job to that server
     * 6. repaint again
     */
    public void handleJob(Job job) {
        jobsHandled.offer(job);

        advanceTimeTo(job.getArrivalTime());
        viz.repaint();

        Server chosenServer = pickServer(job);
        chosenServer.addJob(job);

        viz.repaint();
    }

    /*
     * Finishes all remaining jobs.
     * Since servers work at the same time, the finish time is:
     * current time + the largest remaining work among all servers.
     */
    public void finishUp() {
        double maxRemainingWork = 0.0;

        for (int i = 0; i < serverList.size(); i++) {
            double work = serverList.get(i).remainingWorkInQueue();
            if (work > maxRemainingWork) {
                maxRemainingWork = work;
            }
        }

        advanceTimeTo(time + maxRemainingWork);
        viz.repaint();
    }

    /*
     * Returns how many jobs have been handled.
     */
    public int getNumJobsHandled() {
        return jobsHandled.size();
    }

    /*
     * Returns the average waiting time of all handled jobs.
     * This uses the timeInQueue() value from each job.
     */
    public double getAverageWaitingTime() {
        if (jobsHandled.size() == 0) {
            return 0.0;
        }

        double total = 0.0;

        for (Job job : jobsHandled) {
            total += job.timeInQueue();
        }

        return total / jobsHandled.size();
    }

    /*
     * Each subclass must decide which server gets the job.
     */
    public abstract Server pickServer(Job j);

    /*
     * Draws the whole server farm for the GUI.
     * This method was provided in the project instructions.
     */
    public void draw(Graphics g) {
        double sep = (ServerFarmViz.HEIGHT - 20) / (getServerList().size() + 2.0);
        g.drawString("Time: " + getTime(), (int) sep, ServerFarmViz.HEIGHT - 20);
        g.drawString("Jobs handled: " + getNumJobsHandled(), (int) sep, ServerFarmViz.HEIGHT - 10);

        for (int i = 0; i < getServerList().size(); i++) {
            getServerList().get(i).draw(
                g,
                (i % 2 == 0) ? Color.GRAY : Color.DARK_GRAY,
                (i + 1) * sep,
                getServerList().size()
            );
        }
    }
}