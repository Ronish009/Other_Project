import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.IntStream;

void main() throws InterruptedException {
/*    IO.println("Hello World!");
    IO.println("Thread Name: "+Thread.currentThread().getName());
    Runnable run = ()->{
        System.out.println("This is my Thread : "+Thread.currentThread().getName());
    };
    Thread t = new Thread(run);
    t.start();*/
    System.out.println("Main Thread Started : ");
    System.out.println("Thread Name: "+Thread.currentThread().getName());
    //Virtual Thread
    //var v1 = Thread.startVirtualThread(()->{
        var v1 = Thread.ofVirtual().name("Virtual Thraed").start(()->{
            System.out.println("Virtual Thread Started : ");
            System.out.println("Thread Name: "+Thread.currentThread().getName());
        IntStream.rangeClosed(1, 10).forEach(i->{
            System.out.println(i);
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
          }
        );
    });
    v1.join();
    Thread.sleep(100);
    System.out.println("Main Thread Ended : ");
    

    try(ExecutorService es = Executors.newVirtualThreadPerTaskExecutor()){

        Future<String> f = (Future<String>) es.submit(()->{
                Thread.sleep(1000);
                return "Task Finished by "+Thread.currentThread();

        });
        System.out.println(f.get());


    }catch (Exception ex){
        System.out.println();;
    }

}