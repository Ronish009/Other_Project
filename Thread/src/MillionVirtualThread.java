import java.time.Duration;
import java.time.Instant;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.IntStream;

public class MillionVirtualThread {
    public static final Pattern THREAD_POOL_PATTERN = Pattern.compile("ForkJoinPool-\\d+");
    public static final Pattern WORKER_PATTERN = Pattern.compile("worker-\\d+");

    public static String getThreadName(){
        String threadInfo = Thread.currentThread().toString();
        Matcher poolMatcher = THREAD_POOL_PATTERN.matcher(threadInfo);
        return poolMatcher.find() ? poolMatcher.group() : "pool not found";

    }

    public static String getWorkerName(){
        String threadInfo = Thread.currentThread().toString();
        Matcher poolMatcher = WORKER_PATTERN.matcher(threadInfo);
        return poolMatcher.find() ? poolMatcher.group() : "worker not found";

    }
    static void main(String[] args) throws InterruptedException {
    //Thread-safe sets for unique pool and worker name
        Set<String> forkJoinPoolUsed = ConcurrentHashMap.newKeySet();
        Set<String> platformWorkerThreadUsed = ConcurrentHashMap.newKeySet();

        final int NO_THREADS=100000;
        var virtualThread= IntStream.range(1,NO_THREADS)
                .mapToObj(i->Thread.ofVirtual().unstarted(()->{
                    forkJoinPoolUsed.add(getThreadName());
                    platformWorkerThreadUsed.add(getWorkerName());
                })).toList();

        Instant startime = Instant.now();
        for(var thread:virtualThread){
            thread.start();
        }

        for(var thread:virtualThread){
            thread.join();
        }

        Instant end= Instant.now();
        Duration duration = Duration.between(startime,end);
        System.out.println("Virtual Thread : "+NO_THREADS);
        System.out.println("CPU Core :"+Runtime.getRuntime().availableProcessors());
        System.out.println("Time Taken : "+duration + " ms");
        System.out.println("Thread Pools Size: "+virtualThread.size());
        System.out.println("Thread Pools : ");
        forkJoinPoolUsed.forEach(System.out::println);
        System.out.println("Worker/Platform Thread count : "+platformWorkerThreadUsed.size());
        platformWorkerThreadUsed.forEach(System.out::println);







    }

}
