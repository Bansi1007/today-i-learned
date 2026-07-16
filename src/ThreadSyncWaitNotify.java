
//Importance of Thread Synchronization in Java
//Thread synchronization in Java is a mechanism used to control the access of multiple threads to shared resources to
// avoid data inconsistency. It ensures that only one thread executes a critical section at a time, preventing race conditions.


//Achieved using synchronized keyword, locks, and other concurrency utilities.
//Helps prevent thread interference and memory consistency errors.
//Supports coordination using methods like wait(), notify(), and notifyAll().

//Real-world Example
//Imagine multiple computers connected to a single printer:
//
//If two computers send print jobs simultaneously, the printer might mix their outputs and that leads to invalid results.
//Similarly, threads accessing the same resource without coordination can produce inconsistent data.
class Message {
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

public class ThreadSyncWaitNotify extends Thread {
    static void main(String[] args) throws InterruptedException {
        Message m1 = new Message();
        Thread t1 = new Thread(
                () -> {
                    try {
                        m1.waitForMessage();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
        );

        Thread t2 = new Thread(
                () -> {
                    try {
                        Thread.sleep(4000);
                        m1.sendMsg();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
        );
        t1.start();
       // t1.join(); - not possible as we are waiting for thread - it will be infinite loop - it's called deadlock as code won't go because we wait().
        // Deadlock prevention is a strategy used in computer systems to ensure that different processes can run smoothly without getting stuck waiting for each other forever
        t2.start();
    }


}