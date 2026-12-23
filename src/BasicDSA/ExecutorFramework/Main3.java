package BasicDSA.ExecutorFramework;

import java.sql.Time;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class Main3 {
    public static void main(String[] args) {
        ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(1);
//        scheduledExecutorService.schedule(
//                () -> System.out.println("Task executed after 5 seconds delay !"),
//                5,
//                TimeUnit.SECONDS
//        );

        scheduledExecutorService.scheduleAtFixedRate(
                () -> System.out.println("Task executed after every 5 seconds !"),
                5,
                5,
                TimeUnit.SECONDS
        );

        ScheduledFuture<?> scheduledFuture =
                scheduledExecutorService.scheduleWithFixedDelay(
                        () -> System.out.println("Task executed after every 5 seconds !"),
                5,
                5,
                TimeUnit.SECONDS);
        scheduledExecutorService.schedule( () ->
                {
                  System.out.println("Initiating shutdown...");
                  scheduledExecutorService.shutdown();
                }, 20, TimeUnit.SECONDS
        );



    }
}
