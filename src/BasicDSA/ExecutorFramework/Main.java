package BasicDSA.ExecutorFramework;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(3);
        /*Future<Integer> future = executorService.submit(() -> {
            return 42;
        });*/
        Callable<String> callable = () -> "Hello";
        Future<String> future = executorService.submit(() -> System.out.println("Hello"), "Success");

        System.out.println("Result - " + future.get());

        if (future.isDone()) {
            System.out.println("Task is done !");
        }

        executorService.shutdown();


    }
}