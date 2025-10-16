/**
 * DiningServer.java
 * This class contains the methods called by the  philosophers.
 */
public interface DiningServer {
    void takeForks(int philosopherNumber);
    
    void returnForks(int philosopherNumber);
}
