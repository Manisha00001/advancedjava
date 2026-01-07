
package advancedjava;

class Task1 {
	synchronized void run(){//run next thread only after the completion of one thread 
		try {
			System.out.println(Thread.currentThread().getName());//check the current state
			wait();//wait works only after declaring the sleep time 
			System.out.println(Thread.currentThread().getName());
			
		}catch(InterruptedException e) {
			System.out.println("Error");
		}
		System.out.println("comleted");
		
	}
	synchronized void notifyThread() {
		System.out.println(Thread.currentThread().getName());//check the current state
		notify();//for the working status of thread
	}
		
}

public class MultiThreading {
	public static void main(String[] args) throws InterruptedException{
		Task1 t2=new Task1();
		Thread t=new Thread(()->{t2.run();},"Thread 1");//Thread is used to access task.task works only after creating the thread
		
		Thread t3=new Thread(()->{
			try {
				Thread.sleep(2000);
				t2.notifyThread();
			}
			catch(Exception e) {
				e.printStackTrace();}},"Thread 2");
		t.start();
		Thread.sleep(500);
		t3.start();
		t.join();//join complete one thread completely and move to next thread
		t3.join();//join is used to wait until the one thread completion
		System.out.println("Main Thread");
		
	}

}
