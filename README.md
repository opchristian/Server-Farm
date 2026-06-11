# Server Farm Simulation

This project models a multi-server job processing system using queues. Jobs arrive over time and are assigned to servers based on different dispatcher strategies. The goal is to compare how each strategy affects job waiting time and server workload balance.

## Project Overview

The Server Farm Simulation shows how jobs can be distributed across multiple servers in a computing system. Each server maintains its own queue of jobs, and each job requires a certain amount of processing time. When a job arrives, a dispatcher chooses which server should handle it. The project compares different dispatching strategies to see which one reduces waiting time and balances work more effectively across servers.

## What the Project Does

- Creates a server farm with multiple servers
- Simulates jobs arriving over time
- Assigns jobs using different dispatcher algorithms
- Processes jobs in first-in-first-out order
- Tracks total and average waiting time
- Compares dispatcher performance
- Visualizes server workload during the simulation

## Features

- Queue-based job processing
- Multiple dispatcher strategies
- Server workload tracking
- Average waiting time calculation
- Custom linked list and queue implementation
- Visual server farm simulation
- Test files for checking server and dispatcher behavior

## Tech Stack

- Java
- Object-Oriented Programming
- Custom Queue interface
- Custom LinkedList implementation
- Java AWT Graphics for visualization
- Command-line compilation and execution

## Dispatching Strategies

- **Random Dispatcher:** assigns each job to a random server
- **Round Robin Dispatcher:** sends jobs to servers in order, one after another
- **Shortest Queue Dispatcher:** sends each job to the server with the fewest jobs in its queue
- **Least Work Dispatcher:** sends each job to the server with the least remaining processing work

## Real-World Software Engineering Relevance

This project connects to real systems such as cloud computing, web servers, load balancers, operating systems, and distributed systems. When many users access a website or app at the same time, requests must be distributed across servers to reduce delays and avoid overload. A good dispatching strategy can improve performance, reliability, and scalability. This project demonstrates how algorithm choice affects those outcomes.

## Main Concepts

- Queues
- Linked lists
- Inheritance
- Abstract classes
- Simulation design
- Performance comparison
- Algorithm analysis

## How to Run

Compile the Java files and run:

```bash
javac *.java
javac ServerFarmSimulation.java

Or 
javac *.java
java ServerFarmSimulation