package BasicDSA.Revision;

import java.util.concurrent.CompletableFuture;

public class BiFunctionBiConsumerDemo {
    public static void main(String[] args) {

        CompletableFuture<Integer> price = CompletableFuture.supplyAsync(() -> 100);
        CompletableFuture<Integer> tax = CompletableFuture.supplyAsync(() -> 18);

        // 1. thenCombine -> BiFunction : takes both results, returns a value
        CompletableFuture<Integer> total
        = price.thenCombine(tax, Integer::sum);

        System.out.println("thenCombine - " + total.join());

        // 2. thenAcceptBoth -> BiConsumer : takes both results, returns nothing
        price.thenAcceptBoth(tax, (p, t) ->
                System.out.println("thenAcceptBoth - " + p + " and " + t)).join();
    }
}