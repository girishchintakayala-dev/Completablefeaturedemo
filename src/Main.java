import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class Main {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        // System.out.println("Hello world!");

        CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() -> {
            return 100;
        }).thenApply(value -> value * 2
        ).thenApply(value -> value * 2);

        // System.out.println(future.get());


        CompletableFuture<String> future1 = CompletableFuture.supplyAsync(() -> {
            return "Java";
        }).thenApply(String::toUpperCase).thenApply(str -> str + " 21").exceptionally(e -> {
            System.out.println(e.getMessage());
            return " ";
        });

        System.out.println(future1.get());

        List<String> list = List.of("10","20","30");

        list.forEach(System.out::println);

        list.stream().map(Integer::parseInt).forEach(System.out::println);

        CompletableFuture<Integer> future2 = CompletableFuture.supplyAsync(()->
        {
            return 100;
        }).thenApply(value ->value*2);
        System.out.println(future2.get());
    }
}