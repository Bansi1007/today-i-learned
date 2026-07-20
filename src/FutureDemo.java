import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

//https://www.geeksforgeeks.org/java/future-and-futuretask-in-java/

//It represents the result of an asynchronous computation, a value that will be available in the future after the task completes.


//When you order at a food court, they hand you that buzzer/pager. The buzzer is not the food. It's a promise that food is coming.
//That buzzer is a Future.


//when to use in real world- ExecutorService + Future / CompletableFuture — when you genuinely need parallelism (call 3 APIs at once, process a batch).


//  submit()	Adds a task that returns a result to the list of executing tasks for execution.
//  It returns a Future object which returns the result of the task after completion


//A Future interface provides methods to check if the computation is complete,
// to wait for its completion and to retrieve the results of the computation.

public class FutureDemo {
    static void main(String[] args) throws ExecutionException, InterruptedException {
        Future<Object> futureObj = Executors.newSingleThreadExecutor().submit(() -> {
            TimeUnit.SECONDS.sleep(2);
            return "Hello....";
        });
        while (!futureObj.isDone()) {
            System.out.println("still waiting");
        }

        //The result is retrieved using Future's get() method when the computation has completed, and it blocks until it is completed.
        System.out.println("Result -> " + futureObj.get());
    }
}
