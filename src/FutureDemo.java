import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;


//It represents the result of an asynchronous computation, a value that will be available in the future after the task completes.


//When you order at a food court, they hand you that buzzer/pager. The buzzer is not the food. It's a promise that food is coming.
//That buzzer is a Future.


//when to use in real world- ExecutorService + Future / CompletableFuture — when you genuinely need parallelism (call 3 APIs at once, process a batch).


//  submit()	Adds a task that returns a result to the list of executing tasks for execution.
//  It returns a Future object which returns the result of the task after completion

public class FutureDemo {
    static void main(String[] args) throws ExecutionException, InterruptedException {
        Future<Object> futureObj = Executors.newSingleThreadExecutor().submit(() -> {
            TimeUnit.SECONDS.sleep(2);
            return "Hello....";
        });
        while (!futureObj.isDone()) {
            System.out.println("still waiting");
        }
        System.out.println("Result -> " + futureObj.get());
    }
}
