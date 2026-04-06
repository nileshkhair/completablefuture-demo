package com.demo.local;

import java.util.concurrent.CompletableFuture;

public class CompletableFutureDemo {
    public static void main(String[] args) {
        System.out.println("main thread started :" + Thread.currentThread().getName());
        //supplyAsync()
        CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(4000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return "Completable Future Demo";
        });
        System.out.println("main thread working");
        System.out.println("CompletableFuture Result :" + future.join().toUpperCase());

        //thenAccept()
        CompletableFuture<Integer> future1 = CompletableFuture.supplyAsync(() -> 10);
        CompletableFuture<Integer> result = future1.thenApply(value -> value * 10).thenApply(value -> value + 500);
        result.thenAccept(System.out::println);

        //exceptionally()
        String text = null;
        CompletableFuture.supplyAsync(() -> {
            return text.length();
        }).exceptionally(exception -> {
            System.out.println(exception.getMessage() + " has occurred in CompletableFuture");
            return 0;
        });

        //thenCombine()
        CompletableFuture<Integer> future2 = CompletableFuture.supplyAsync(() -> {
            return 50;
        });
        CompletableFuture<Integer> future3 = CompletableFuture.supplyAsync(() -> {
            return 60;
        });

        future2.thenCombine(future3, Integer::sum).thenApply(add -> add * 2).thenAccept(System.out::println);

        //allOf()
        CompletableFuture<String> future4 = CompletableFuture.supplyAsync(() -> {
            return "today";
        });
        CompletableFuture<String> future5 = CompletableFuture.supplyAsync(() -> {
            return "is";
        });
        CompletableFuture<String> future6 = CompletableFuture.supplyAsync(() -> {
            return "sunday";
        });

        CompletableFuture<Void> allFutures = CompletableFuture.allOf(future4, future5, future6);
        allFutures.thenRun(() -> {
            String allFuturesResult = future4.join() + " " + future5.join() + " " + future6.join();
            System.out.println("allFuturesResult: " + allFuturesResult);
        });

        System.out.println("main thread terminated");
    }
}

