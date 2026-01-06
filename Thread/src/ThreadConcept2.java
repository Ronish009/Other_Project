import java.util.concurrent.ExecutionException;

void main() throws  InterruptedException, ExecutionException {
    Runnable r = ()->{
      Thread t = Thread.currentThread();
        System.out.println("@@@@@@@@@@@Starting Task@@@@@@@@@@");
        System.out.println("Thread Object : "+t);
        System.out.println("Thread Name : "+t.getName());
        System.out.println("Is Virtual Thread : "+t.isVirtual());
        System.out.println("Is Daemon : "+t.isDaemon());
    };

    Thread t = new Thread(r);
    t.start();
    t.join();

    Thread t2 = Thread.startVirtualThread(r);
    t2.join();

    System.out.println("Platform Thread Builder=================");
    Thread platformThread = Thread.ofPlatform().name("Platform-Thread").start(r);
    platformThread.join();

    System.out.println("Virtual Thread Started Immediately=================");
    Thread VirtualThread = Thread.ofVirtual().name("Virtual-Thread").start(r);
    VirtualThread.join();

    System.out.println("Virtual Thread Unstarted =================");
    Thread unstartedVirtual=Thread.ofVirtual().name("Virtual-Thread").unstarted(r);
    System.out.println("Before Started :" +unstartedVirtual.getState());
    unstartedVirtual.start();
    System.out.println("After Started :" +unstartedVirtual.getState());
    unstartedVirtual.join();






}