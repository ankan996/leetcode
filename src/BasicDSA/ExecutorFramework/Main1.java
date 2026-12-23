package BasicDSA.ExecutorFramework;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main1 {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(2);
        Future<Integer> future = executorService.submit(() -> (1 + 1));
        Integer i = future.get();
        System.out.println("Sum is - " + i);
        executorService.shutdown();
        System.out.println("Shutdown - " + executorService.isShutdown());
        System.out.println("Terminated - " + executorService.isTerminated());
    }
}
