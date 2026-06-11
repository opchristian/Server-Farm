// /*
// file name:      ServerFarmSimulation.java
// Authors:        Ike Lage
// last modified:  03/07/2024
// */

// public class ServerFarmSimulation {

//     public static void main(String[] args) {

//         // You can explore how these change your results if you want!
//         // How often a new job arrives at the server farm, on average
//         int meanArrivalTime = 3;
//         // How long a job takes to process, on average
//         int meanProcessingTime = 100;

//         // Debugging settings
//         int numServers = 4; // Numbers of servers in the farm
//         int numJobs = 10; // Number of jobs to process
//         boolean showViz = true; // Set to true to see the visualization, and false to run your experiments
//         // to speed up the display, you can decrease the sleep time in the ServerFarmViz class.

//         // Main experiment settings
//         /**
//          * int numServers = 34 ; //Numbers of servers in the farm
//          * int numJobs = 10000000 ; //Number of jobs to process
//          * boolean showViz = false ; //Set to true to see the visualization, and false
//          * to run your experiments
//          */

//         String dispatcherType = "random"; // Which jobDispatcher to use

//         // Initialize the job maker with the mean arrival and processing time
//         JobMaker jobMaker = new JobMaker(meanArrivalTime, meanProcessingTime);

//         // Create a dispatcher of the appropriate type
//         JobDispatcher dispatcher = null;
//         if (dispatcherType == "random") {
//             dispatcher = new RandomDispatcher(numServers, showViz);
//         } else if (dispatcherType == "round") {
//             dispatcher = new RoundRobinDispatcher(numServers, showViz);
//         } else if (dispatcherType == "shortest") {
//             dispatcher = new ShortestQueueDispatcher(numServers, showViz);
//         } else if (dispatcherType == "least") {
//             dispatcher = new LeastWorkDispatcher(numServers, showViz);
//         }

//         // Have the dispatched handle the specified number of jobs
//         for (int i = 0; i < numJobs; i++) {
//             dispatcher.handleJob(jobMaker.getNextJob());
//         }
//         dispatcher.finishUp(); // Finish all of the remaining jobs in Server queues

//         // Print out the mean processing time
//         System.out.println("Dispatcher: " + dispatcherType + ", Avg. Wait time: " + dispatcher.getAverageWaitingTime());

//     }

// }

/*
file name:      ServerFarmSimulation.java
Authors:        Christian Dwamenah Opoku
last modified:  03/20/2026

Purpose:
This file runs the required experiments for Project 4.
It compares the 4 dispatchers and then checks how average
waiting time changes for ShortestQueueDispatcher as the
number of servers goes from 30 to 40.
*/

public class ServerFarmSimulation {

    /*
     * Runs one simulation and returns the average waiting time.
     */
    public static double runSimulation(String dispatcherType, int numServers, int numJobs,
                                       int meanArrivalTime, int meanProcessingTime, boolean showViz) {

        JobMaker jobMaker = new JobMaker(meanArrivalTime, meanProcessingTime);
        JobDispatcher dispatcher = null;

        if (dispatcherType.equals("random")) {
            dispatcher = new RandomDispatcher(numServers, showViz);
        } else if (dispatcherType.equals("round")) {
            dispatcher = new RoundRobinDispatcher(numServers, showViz);
        } else if (dispatcherType.equals("shortest")) {
            dispatcher = new ShortestQueueDispatcher(numServers, showViz);
        } else if (dispatcherType.equals("least")) {
            dispatcher = new LeastWorkDispatcher(numServers, showViz);
        }

        for (int i = 0; i < numJobs; i++) {
            dispatcher.handleJob(jobMaker.getNextJob());
        }

        dispatcher.finishUp();
        return dispatcher.getAverageWaitingTime();
    }

    public static void main(String[] args) {

        // given experiment settings
        int meanArrivalTime = 3;
        int meanProcessingTime = 100;
        int numJobs = 10000000;
        boolean showViz = false;

        // --------------------------------------------------
        // Required Result 1
        // Compare all 4 dispatchers with 34 servers
        // --------------------------------------------------
        int numServers = 34;

        System.out.println("Required Result 1");
        System.out.println("Comparing dispatchers with 34 servers and 10,000,000 jobs");
        System.out.println("meanArrivalTime = 3, meanProcessingTime = 100");
        System.out.println();

        double randomAvg = runSimulation("random", numServers, numJobs, meanArrivalTime, meanProcessingTime, showViz);
        double roundAvg = runSimulation("round", numServers, numJobs, meanArrivalTime, meanProcessingTime, showViz);
        double shortestAvg = runSimulation("shortest", numServers, numJobs, meanArrivalTime, meanProcessingTime, showViz);
        double leastAvg = runSimulation("least", numServers, numJobs, meanArrivalTime, meanProcessingTime, showViz);

        System.out.println("Dispatcher\t\tAverage Waiting Time");
        System.out.println("---------------------------------------------");
        System.out.println("RandomDispatcher\t" + randomAvg);
        System.out.println("RoundRobinDispatcher\t" + roundAvg);
        System.out.println("ShortestQueueDispatcher\t" + shortestAvg);
        System.out.println("LeastWorkDispatcher\t" + leastAvg);
        System.out.println();

        // --------------------------------------------------
        // Required Result 2
        // ShortestQueueDispatcher with servers from 30 to 40
        // --------------------------------------------------
        System.out.println("Required Result 2");
        System.out.println("ShortestQueueDispatcher from 30 to 40 servers");
        System.out.println("meanArrivalTime = 3, meanProcessingTime = 100");
        System.out.println();
        System.out.println("Servers\tAverage Waiting Time");
        System.out.println("--------------------------------");

        for (int servers = 30; servers <= 40; servers++) {
            double avgWait = runSimulation("shortest", servers, numJobs, meanArrivalTime, meanProcessingTime, showViz);
            System.out.println(servers + "\t" + avgWait);
        }
    }
}