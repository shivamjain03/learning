package com.example.learning_shivam.multithreading.executor;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorBasic {

    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        for (int i=0;i<20;i++){
            int taskId = i;
            executor.submit(()->{
                System.out.println("task "+taskId + " executed by "+ Thread.currentThread().getName());
            });

        }
        executor.shutdown();
    }
}
