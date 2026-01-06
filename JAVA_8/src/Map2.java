import java.util.HashMap;
import java.util.Scanner;
import java.util.function.BiFunction;

class NumberException extends RuntimeException{
	public NumberException(String message) {
		super(message);
	}
}

class PrintEvenOddNumber{
	  boolean odd;  
	    int counter = 1; 
	    int MAX;  
	    public void printOddNumbers() {  

	        synchronized (this) {  
	            while (counter <MAX) {  
	                while (!odd) {
	                    try {  
	                        wait();  
	                    } catch (InterruptedException e) {   
	                        e.printStackTrace();  
	                    }  
	                }  
	                // print odd thread 
	                System.out.println("Odd  :" + counter);   
	                counter++;  
	                odd = false;
	                notify();  
	                
	            }  
	        }  
	    }  
	    
	    public void printEvenNumbers() {  
	        

	        synchronized (this) {  
	            while (counter < MAX) {  
	                while (odd) {
	                    try {  
	                        wait();   
	                    } catch (InterruptedException e) {  
	                        e.printStackTrace();  
	                    }  
	                }  
	                // print odd thread  
	                System.out.println("Even :" + counter);  
	                counter++;  
	                odd = true;  
	                notify();  
  
	            }  
	        }  
	
}
}
public class Map2 {
	public static void main(String[] args) {
		final PrintEvenOddNumber obj = new PrintEvenOddNumber();
		obj.odd=true;
		System.out.print("Enter The number from 1 to 100");		
		Scanner sc = new Scanner(System.in);
		obj.MAX=sc.nextInt();
		if(obj.MAX>100) {
			throw new NumberException("Number is not in the Range");
		}
		sc.close();
		Runnable r = ()->obj.printEvenNumbers();
		Runnable r1 = ()->obj.printOddNumbers();
		Thread t = new Thread(r1);
		Thread t1= new Thread(r);
		t.start();
		t1.start();
	}
}
