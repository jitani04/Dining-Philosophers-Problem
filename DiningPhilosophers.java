/**
 * DiningPhilosophers.java
 * This program starts the dining philosophers problem.
 */

public class DiningPhilosophers {
    public static void main(String[] args) {
        int totalPhilosophers = 5;
        DiningServer diningServer = new DiningServerImpl(totalPhilosophers);
        
        //array of philosopher threads
        Thread[] philosopherThreads = new Thread[totalPhilosophers];

        for (int i = 0; i < totalPhilosophers; i++) {
            philosopherThreads[i] = new Thread(new Philosopher(i, diningServer));
        }

        // Start philosopher threads
        for (int i = 0; i < totalPhilosophers; i++) {
            philosopherThreads[i].start();
        }
    }
}
