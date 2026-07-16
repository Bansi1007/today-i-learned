import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

//The ExecutorService interface extends Executor by adding methods that help manage and control the execution of threads.
class Message2 {
    synchronized   void waitForMessage() throws InterruptedException {
        System.out.println("Waiting for Notification");
        //In Java, the wait() method is used for inter-thread communication, allowing threads to coordinate execution.
        // It pauses a thread and releases the lock so that other threads can perform tasks.
        // The thread resumes only when notified using notify() or notifyAll().
        wait();
        System.out.println("Notification Received");
    }

    synchronized void sendMsg() {
        System.out.println("Sending Notification");
        //The notify() method in Java is used for inter-thread communication to wake up a thread that is waiting on an object’s monitor.
        notify();
    }
}

public class ExecutorServiceFramework extends Thread {
    static void main(String[] args) throws InterruptedException {
        Message m1 = new Message();
       // Instead of creating and managing threads manually, developers can submit tasks to an executor, which handles thread scheduling and execution efficiently.
        //Improves application performance by reusing threads through thread pools.


        //Imagine you own a pizza shop.
        //The old way (raw Thread): Every time an order comes in, you hire a brand new chef, they make one pizza, and then you fire them. Order #2 comes → hire another chef → fire them. That's expensive and silly. That's new Thread(...).start().
        //ExecutorService = you hire 3 chefs permanently and give them a shared order-board. Orders go on the board, whichever chef is free grabs the next one. Nobody gets hired or fired. This is called a thread pool.
        ExecutorService es
                = Executors.newFixedThreadPool(2);
;       es.execute(
                () -> {
                    try {
                        m1.waitForMessage();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
        );

        es.execute(
                () -> {
                    try {
                        Thread.sleep(4000);
                        m1.sendMsg();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
        );

    }


}
