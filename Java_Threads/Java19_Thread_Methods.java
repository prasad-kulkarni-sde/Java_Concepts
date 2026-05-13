package Java_Threads;

class thrd extends Thread{
    public void run(){
        int i=5;
        while(i>0){
            System.out.println("Hello");
            Thread.yield();
//            try {
//                Thread.sleep(1000);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
            i--;
        }
    }
}
class thrd1 extends Thread{
    public void run(){
        int i=5;
        while(i>0){
            System.out.println("World");
//            try {
//                Thread.sleep(1000);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
            i--;
        }
    }
}
public class Java19_Thread_Methods {
    public static void main(String[] args) throws InterruptedException {
        thrd mythrd= new thrd();
        thrd1 mythrd1= new thrd1();
        mythrd.interrupt();
        Thread.sleep(1000);
        mythrd.setDaemon(true);
        mythrd.start();
        mythrd1.start();
        Thread.yield();
        mythrd.interrupt();
        System.out.println(Thread.interrupted());
    }
}

/*1. interrupt()
🔹 Purpose:
Used to interrupt a thread — i.e., request it to stop what it’s doing. It doesn't forcefully stop the thread but sets an
 "interrupted" flag, which the thread can check to gracefully exit.

🔹 Common Use Case:
When you want a thread to stop early (e.g., user cancels a task), you call interrupt() on it.

🔹 Behavior:
If the thread is sleeping, waiting, or blocked, it throws an InterruptedException.

- If it's doing regular work (e.g., looping), you have to manually check Thread.interrupted() or isInterrupted() inside the thread.
----------------------------------------------------------------------------------------------------------------------------------

 2. join()
🔹 Purpose:
Used to wait for a thread to finish its execution before the current thread continues.

🔹 Common Use Case:
To make sure a child thread completes before the main thread continues, like during loading or setup tasks.

🔹 Behavior:
The calling thread waits until the thread on which join() is called completes.

There is also join(long millis) and join(long millis, int nanos) to wait with a timeout.
----------------------------------------------------------------------------------------------------------------------------

3. sleep(long millis)
🔹 Purpose:
Used to pause the execution of the current thread for a specified time (in milliseconds).

🔹 Common Use Case:
To delay execution, simulate wait time, or throttle a loop.

🔹 Behavior:
It doesn't release locks if the thread holds any.

It throws InterruptedException if the thread is interrupted while sleeping.
-----------------------------------------------------------------------------------------------------------------------------

 4. yield()
🔹 Purpose:
Used to suggest to the thread scheduler that the current thread is willing to pause to allow other threads (of equal priority) to
execute.

🔹 Common Use Case:
Rarely used, but might be helpful in multithreaded performance testing or cooperative multitasking.

🔹 Behavior:
It doesn't guarantee that the thread will pause.

It does not block or sleep the thread — just gives a chance to others.

----------------------------------------------------------------------------------------------------------------------------

✅ First: What is a daemon thread in Java?
A daemon thread is a background thread that provides services to user threads. It's not essential to the program's lifecycle.
 If only daemon threads remain running, the JVM will terminate automatically, even if those threads haven't finished their work.

🔹 Example of daemon threads:
1. Garbage collector (GC)
2. Finalizer threads
3. Background monitoring/logging threads

✅ What does setDaemon(true) do?
✔️ Marks the thread as a daemon thread.
❗ Must be called before start() — calling it after start() throws IllegalThreadStateException.

✅ So why do we even need setDaemon() if the JVM can create its own GC threads?
You're right that some daemon threads (like GC) are created internally by the JVM, but as developers, we use setDaemon(true) when:

1.Background service/helper for user threads
     You may create threads for background work (e.g., logging, file cleanup, network pings), and you don’t want them
     to block JVM shutdown.

2. Prevent hanging programs
      Sometimes user programs hang indefinitely if non-daemon threads are still alive. Using daemon threads avoids this.

3.Timers or scheduled tasks
       When using Timer, by default, it uses non-daemon threads, which can keep the app alive. If you don’t want that:

❌ What daemon threads should not be used for:
You should not rely on them for critical application logic or saving important data.

If the JVM shuts down, they may be killed midway
*/

