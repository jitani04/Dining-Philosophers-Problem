/**
DiningServerImpl.java
**/
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class DiningServerImpl implements DiningServer {
    private final Lock[] forks;
    private int[] forkOwner;  // To track the philosopher who has each fork

    public DiningServerImpl(int totalPhilosophers) {
        forks = new Lock[totalPhilosophers];
        forkOwner = new int[totalPhilosophers];
        for (int i = 0; i < totalPhilosophers; i++) {
            forks[i] = new ReentrantLock();
            forkOwner[i] = -1;  // Initialize fork ownership to -1 (no one)
        }
    }

    @Override
    public void takeForks(int philNumber) {//take forks and set owners
        int leftFork = philNumber;
        int rightFork = (philNumber + 1) % forks.length;

        forks[leftFork].lock();
        forkOwner[leftFork] = philNumber;

        forks[rightFork].lock();
        forkOwner[rightFork] = philNumber;

        //printing a message showing which philosopher each L and R are with
        System.out.println("Fork #" + leftFork + " is with " + philNumber);
        System.out.println("Fork #" + rightFork + " is with " + philNumber);
    }

    @Override
    public void returnForks(int philNumber) {//release forks and reset owners
        int leftFork = philNumber;
        int rightFork = (philNumber + 1) % forks.length;

        forks[leftFork].unlock();
        forkOwner[leftFork] = -1;

        forks[rightFork].unlock();
        forkOwner[rightFork] = -1;

        //printing a message showing who released what the L and R forks
        System.out.println("Fork #" + leftFork + " is released by " + philNumber);
        System.out.println("Fork #" + rightFork + " is released by " + philNumber);
    }
}
