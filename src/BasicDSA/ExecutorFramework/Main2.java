package BasicDSA.ExecutorFramework;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class Main2 {
    public static void main(String[] args) throws ExecutionException, InterruptedException, CancellationException, TimeoutException {
        ExecutorService executorService = Executors.newFixedThreadPool(2);

        Callable<Integer> callable1 = () -> {
            System.out.println("Task - 1");
            Thread.sleep(1000);
            return 1;
        };
        Callable<Integer> callable2 = () -> {
            System.out.println("Task - 2");
            Thread.sleep(1000);
            return 2;
        };
        Callable<Integer> callable3 = () -> {
            System.out.println("Task - 3");
            Thread.sleep(1000);
            return 3;
        };

        List<Callable<Integer>> list = Arrays.asList(callable1, callable2, callable3);
        //List<Future<Integer>> futures = executorService.invokeAll(list, 1, TimeUnit.SECONDS);
        Integer i = executorService.invokeAny(list, 1, TimeUnit.SECONDS);
//        for (Future<Integer> future : futures) {
//            System.out.println(future.get());
//        }
        System.out.println(i);
        executorService.shutdown();
        System.out.println("Hello World");
    }
}
