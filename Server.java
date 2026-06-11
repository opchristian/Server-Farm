/*
 * Christian Dwamenah Opoku
 * CS231
 * Project 4
 * Professor: Isaac Lage
 * Date: March 20th, 2026
 *
 * Purpose:
 * This file defines the Server class for the server farm simulation.
 * A server stores jobs in a queue, processes them in FIFO order,
 * and keeps track of remaining work, total waiting time, and queue size.
 */

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Toolkit;

/**
 * Server class for the server farm simulation.
 * 
 * A Server stores jobs in a FIFO queue and processes them in arrival order.
 * It also keeps track of:
 * - the current system time for this server
 * - the total remaining work in the queue
 * - the total waiting time of finished jobs
 * - the number of jobs currently in the queue
 */
public class Server {

    // Queue of jobs assigned to this server
    private Queue<Job> jobs;

    // Current time on this server's clock
    private double systemTime;

    // Total remaining processing time of all jobs still in the queue
    private double remainingTime;

    // Total time spent in the system by all completed jobs
    private double totalWaitingTime;

    // Number of jobs currently in the queue
    private int size;

    /**
     * Constructs an empty server.
     * At the beginning:
     * - queue is empty
     * - time is 0
     * - remaining work is 0
     * - total waiting time is 0
     * - size is 0
     */
    public Server() {
        jobs = new LinkedList<Job>();
        systemTime = 0.0;
        remainingTime = 0.0;
        totalWaitingTime = 0.0;
        size = 0;
    }

    /**
     * Adds a new job to the end of the server's queue.
     * Also updates:
     * - total remaining work
     * - queue size
     * 
     * @param job the job to add
     */
    public void addJob(Job job) {
        jobs.offer(job);
        remainingTime += job.getProcessingTimeRemaining();
        size++;
    }

    /**
     * Advances this server forward in time until the given time.
     * 
     * The elapsed time is used to process jobs at the front of the queue.
     * Jobs are processed in FIFO order.
     * 
     * Cases:
     * - if enough time exists to finish the front job, remove it and continue
     * - otherwise, partially process the front job and stop
     * 
     * @param time the new time to process to
     */
    public void processTo(double time) {
        // If asked to go backward in time, do nothing
        if (time < systemTime) {
            return;
        }

        // Amount of time available for processing
        double timeAvailable = time - systemTime;

        // Keep working while there is time left and jobs remain
        while (timeAvailable > 0 && jobs.peek() != null) {
            Job current = jobs.peek(); // look at front job
            double workLeft = current.getProcessingTimeRemaining();

            // Case 1: enough time to finish the current job
            if (workLeft <= timeAvailable) {
                // Process the whole remaining job
                current.process(workLeft, systemTime);

                // Advance the server clock by the work just done
                systemTime += workLeft;

                // Reduce available time
                timeAvailable -= workLeft;

                // Reduce total remaining work in the queue
                remainingTime -= workLeft;

                // Remove finished job from the queue
                Job finished = jobs.poll();

                // Add this job's total time in system to total waiting time
                totalWaitingTime += finished.timeInQueue();

                // One less job in the queue
                size--;
            }
            // Case 2: not enough time to finish the current job
            else {
                // Process only part of the job
                current.process(timeAvailable, systemTime);

                // Reduce remaining work by the amount processed
                remainingTime -= timeAvailable;

                // Move server clock forward to the target time
                systemTime += timeAvailable;

                // No more time left after partial processing
                timeAvailable = 0;
            }
        }

        // Make sure the clock ends exactly at the requested time
        systemTime = time;
    }

    /**
     * Returns the total remaining work still in the queue.
     * 
     * @return total remaining processing time
     */
    public double remainingWorkInQueue() {
        return remainingTime;
    }

    /**
     * Returns the total waiting time for all jobs completed so far.
     * 
     * @return total waiting time
     */
    public double getTotalWaitingTime() {
        return totalWaitingTime;
    }

    /**
     * Returns the number of jobs currently in this server's queue.
     * 
     * @return queue size
     */
    public int size() {
        return size;
    }

    /**
     * Draws this server in the provided GUI.
     * This method was provided by the project instructions.
     * 
     * @param g graphics object
     * @param c color to draw the workload bar
     * @param loc vertical location
     * @param numberOfServers total number of servers in the simulation
     */
    public void draw(Graphics g, Color c, double loc, int numberOfServers) {
        double sep = (ServerFarmViz.HEIGHT - 20) / (numberOfServers + 2.0);

        g.setColor(Color.BLACK);
        g.setFont(new Font(
                g.getFont().getName(),
                g.getFont().getStyle(),
                (int) (72.0 * (sep * .5) / Toolkit.getDefaultToolkit().getScreenResolution())
        ));

        g.drawString("Work: " + (remainingWorkInQueue() < 1000 ? remainingWorkInQueue() : ">1000"),
                2, (int) (loc + .2 * sep));
        g.drawString("Jobs: " + (size() < 1000 ? size() : ">1000"),
                5, (int) (loc + .55 * sep));

        // Draw workload bar
        g.setColor(c);
        g.fillRect((int) (3 * sep), (int) loc, (int) (.8 * remainingWorkInQueue()), (int) sep);

        // Draw server status circle outline
        g.drawOval(2 * (int) sep, (int) loc, (int) sep, (int) sep);

        // Green means idle, red means busy
        if (remainingWorkInQueue() == 0) {
            g.setColor(Color.GREEN.darker());
        } else {
            g.setColor(Color.RED.darker());
        }

        g.fillOval(2 * (int) sep, (int) loc, (int) sep, (int) sep);
    }
}