/**
 * Philosopher.java
 * This class represents each philosopher thread.
 * Philosophers alternate between eating and thinking.
 */
import java.util.Random;

public class Philosopher implements Runnable {
    private int philosopherNumber;
    private DiningServer diningServer;
    private Random random = new Random();

    public Philosopher(int philosopherNumber, DiningServer diningServer) {
        this.philosopherNumber = philosopherNumber;
        this.diningServer = diningServer;
    }

    @Override
    public void run() {
        while (true) {
            // Think (sleep for a random period between 1 and 3 seconds)
              try {
                  long thinkingTime = random.nextInt(3000) + 1000;
                  System.out.println("Philosopher #" + philosopherNumber + " took " + thinkingTime + "ms thinking");
                  Thread.sleep(thinkingTime);
              }catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            // Hungry, try to eat
          System.out.println("Philosopher #" + philosopherNumber + " is hungry.");
          diningServer.takeForks(philosopherNumber);

            // Eat (sleep for a random period between 1 and 3 seconds)
            try {
              long eatingTime = random.nextInt(3000) + 1000;
              System.out.println("Philosopher #" + philosopherNumber + " took " + eatingTime + "ms eating");
              Thread.sleep(random.nextInt(3000) + 1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            // Finished eating, return forks
            System.out.println("Philosopher " + philosopherNumber + " finished eating.");
            diningServer.returnForks(philosopherNumber);
        }
    }
}
