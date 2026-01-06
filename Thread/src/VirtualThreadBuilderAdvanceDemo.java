public class VirtualThreadBuilderAdvanceDemo {
    private static final InheritableThreadLocal<String> userContext = new InheritableThreadLocal<>();

    public static void main(String[] args) throws Exception {
        userContext.set("ParentUser-A");
        Runnable r = ()->{
          String ThreadName = Thread.currentThread().getName();
          String contextValue=userContext.get();
          System.out.println( " Thread :"+ThreadName + " inheritedUserContext:"+contextValue);
        };

        //Virtual Thread that inherit Thread-Local Value from parent

        Thread inheritedTrue = Thread.ofVirtual().name("Inherited-True-Thread")
                .inheritInheritableThreadLocals(true)
                .start(r);


        //Virtual Thread that doesn't inherit Thread-Local Value from parent
        Thread inheritedNotTrue = Thread.ofVirtual().name("Inherited-Not-True-Thread")
                .inheritInheritableThreadLocals(false)
                .start(r);

        inheritedTrue.join();
        inheritedNotTrue.join();

        System.out.println("Virtual Thread : UncaughtExceptionHandler Demo==");

        Runnable fault=()->{
          throw new RuntimeException("failure");
        };



        Thread errorHandler = Thread.ofVirtual().name("Exception-Thread")
                .uncaughtExceptionHandler((t,e)->{
                    System.err.println("Uncaught Exception in Thread :[ " +t.getName() +" ] "+e.getMessage());
                })
                .start(fault);
        errorHandler.join();

    }
}
