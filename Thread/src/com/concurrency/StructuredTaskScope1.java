package com.concurrency;

import java.time.Instant;
import java.util.*;
import java.util.concurrent.*;

public class StructuredTaskScope1 {

    public static String getAirpot(String name) {
        var map = Map.of("AUS", "australia", "IND", "india", "RUS", "russia", "CAN", "canada");
        var airpot = map.get(name);
   /*try {
      Thread.sleep(1000);
       } catch (InterruptedException ex) {
           throw new RuntimeException(ex);
       }*/
        if (airpot == null) {
            throw new RuntimeException("Airpot not found, it is invalid : " + name);
        }
        System.out.println(Thread.currentThread());
        if(!name.equals("AUS")){
            try {
                Thread.sleep(5000);
            } catch (InterruptedException ex) {
                System.out.println(ex);
                throw new RuntimeException(ex);
            }
        }else{
            try {
                Thread.sleep(1000);
            } catch (InterruptedException ex) {
                System.out.println(ex);
                throw new RuntimeException(ex);
            }
        }

        System.out.println("Done Processing : " + airpot);
        return airpot;
    }

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        List<String> list = Arrays.asList("AUS", "IND","DSA","RUS", "CAN","TAS");
        //Executer Framework
      /*
        var executer = Executors.newFixedThreadPool(10);
        var future = new ArrayList<Future<String>>();
        for (var l : list) {
            future.add(executer.submit(() -> getAirpot(l)));
        }
        for (var f : future) {
            try {
                System.out.println(f.get());
            }catch (InterruptedException | ExecutionException e) {
                System.out.println(e.getMessage());
            }
        }
         executer.shutdown();
        executer.awaitTermination(10, TimeUnit.SECONDS);*/
        try(var scope = new StructuredTaskScope.ShutdownOnSuccess<String>()) {
            var tasks = new ArrayList<StructuredTaskScope.Subtask>();
            for (String str : list) {
                tasks.add(scope.fork(() -> getAirpot(str)));
            }
            //scope.join();
            //scope.throwIfFailed();
            scope.joinUntil(Instant.now().plusSeconds(10));
            //System.out.println(scope.result());
            for (var task : tasks) {
                System.out.println(task.get());
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

