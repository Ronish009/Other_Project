import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class VirtualThreadBatchProcessor {
    private static final int task_count=100;
    private static final String external_url="https://postman-echo.com/delay/4";
    private static final String external_url_with_throttling="https://randomuser.me/api";

    public static void PerformIOBoundTask(int taskid){
        long start=System.nanoTime();
        try{
            HttpClient httpClient = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder(URI.create(external_url)).GET().build();
            HttpResponse<String> response = httpClient.send(request,HttpResponse.BodyHandlers.ofString());
            long end=System.nanoTime();
            System.out.println("Task Id: "+taskid);
            System.out.println("Time Taken in ms : "+(end-start)/100000);
            System.out.println("Is Thread Virtual :"+Thread.currentThread().isVirtual());
            System.out.println("Response Status Code :"+response.statusCode());

        }catch (IOException | InterruptedException e){
            System.out.println(e.getMessage());
        }
    }
    static void main(String[] args) throws InterruptedException {
        System.out.println("Platform Thread Processor Started");
        System.out.println("Available Processor: "+Runtime.getRuntime().availableProcessors());
        ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor();
        long start=System.nanoTime();

        for(int i=0;i<task_count;i++) {
            int taskid=i;
            executor.submit(()->PerformIOBoundTask(taskid));
        }
        executor.shutdown();
        executor.awaitTermination(10, TimeUnit.MINUTES);
        long end=System.nanoTime();
        System.out.println("Platform Thread Processor Ended in ms: "+(end-start)/100000);

    }
}
