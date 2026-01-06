import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class VirtualThreadMountUnMount {
    public static void log(String message){
        Thread thread=Thread.currentThread();
        System.out.printf("[%-20s] Thread:%s (Virtual:%s), Object: %s%n",
                message,
                thread.getName(),
                thread.isVirtual(),
                thread
                );
    }

    public static void SleepFor(int amount, ChronoUnit unit){
    try{
        Thread.sleep(Duration.of(amount, unit));
    } catch (Exception e) {
        throw new RuntimeException(e);
    }
    }
    public static void main(String...args) throws InterruptedException {
        System.setProperty("jdk.virtualThreadScheduler.parallelism",String.valueOf(16));
        int No_of_Thread=10;
        System.out.println(System.getProperty("jdk.virtualThreadScheduler.parallelism"));
        Runnable taskWithLogAndSleep = ()->{
          log("Starting Task - Initial Mount");
          //This will cause unmount
          SleepFor(500, ChronoUnit.MICROS);
          log("After Re-mount");
        };

        List<Thread> list = new ArrayList<>();

        for(int i=0;i<No_of_Thread;i++){
            Thread vThread=Thread.ofVirtual().unstarted(taskWithLogAndSleep);
            list.add(vThread);
        }

        for(Thread t:list){
            t.start();
        }

        for(Thread t:list){
            t.join();
        }
        System.out.println(Runtime.getRuntime().availableProcessors());
    }
}
