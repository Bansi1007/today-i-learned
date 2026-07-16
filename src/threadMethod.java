 class Demo extends Thread {

    @Override
    public void run() {
        for (int i=0;i<=4;i++){
            System.out.println(i+"by"+Thread.currentThread().getName());

            try {

                //The Thread.sleep() method in Java is used to pause the execution of the
                // currently running thread for a specified amount of time.
                Thread.sleep(2000);
            } catch (InterruptedException e) {
               e.printStackTrace();
            }
        }
    }
}
public class threadMethod{
   public static void main() throws InterruptedException {
      Demo t1 = new Demo();
      Demo t2 = new Demo();
      Demo t3 = new Demo();

      //The join() method is used to make the current thread wait until the target thread completely finishes
       // its execution. Waits until the thread completely finishes
        t1.start();
        t1.join();
        t2.start();
        t2.join();
        t3.start();
    }

        }
