package com.ron.inetpsa;

import java.util.Timer;
import java.util.TimerTask;

class Helper extends TimerTask
{
    public static int i = 0;
    public void run()
    {
        System.out.println("Timer ran" + ++i);
        if(i == 4)
        {
            synchronized(TimeTask1.obj)
            {
                TimeTask1.obj.notify();
            }
        }
    }
     
}


public class TimeTask1 {
	public static TimeTask1 obj;
	public static void main(String[] args) throws InterruptedException {
		obj = new TimeTask1();
		Timer t = new Timer();
		TimerTask task = new Helper();
		t.schedule(task, 1000, 3000);
		System.out.println(task.scheduledExecutionTime());
		synchronized (obj) {
		  obj.wait();	
		}
		System.out.println(task.cancel() + "Cancelled");
		
		t.cancel();

	}

}
