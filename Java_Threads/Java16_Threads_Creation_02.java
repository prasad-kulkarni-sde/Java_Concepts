package Java_Threads;

class mythread3 implements Runnable{

    @Override
    public void run() {
        System.out.println("Hello, I'm thread 3 from interface runnable");
    }
}
class mythread4 implements Runnable{

    @Override
    public void run() {
        System.out.println("Hello, I'm thread 4 from interface runnable");
    }
}

public class Java16_Threads_Creation_02 {
    public static void main(String[] args) /*throws InterruptedException*/ {
    mythread3 my3= new mythread3();
    mythread4 my4= new mythread4();
    Thread T1= new Thread(my3);
    Thread T2= new Thread(my4);
    T1.start();
    //T1.join();
    T2.start();
    /* 1. Here, as it is a thread, it does not guarantee whether T1 will be executed first or T2 will be executed
       anything can be executed based on cpu's free time and T1 does execute first just because it was written ahead of T2
       2. If you want T1 to get executed ahead of T2, use T1.join() method and add throws InterruptedException front
          of main() function
       3. Because join() is a blocking method — it makes the current thread (like main) wait for another thread to finish.
          While it's waiting, there's a chance that the waiting thread could be interrupted by another thread. So the JVM
          requires you to handle or declare the potential for an InterruptedException.
     */
    }
}

/* As we know there are two types with which we can create threads in java, let's check their pros and cons
1. Extending thread class

🔹 Benefits:
✅ Simple and Quick	- Very easy to use for small programs. Just extend and override run()
✅ Direct Access to Thread Methods	- Since you're extending Thread, you can directly call methods like
                                      getName(), sleep(), join(), etc. without needing a separate Thread object

🔹 Limitations:
❌ Can't Extend Any Other Class	- Java doesn’t support multiple inheritance — if you extend Thread, you can't extend any other class.
❌ Tightly Coupled Design -	Logic is mixed with thread creation, making it less flexible or reusable.

2. Implementing Runnable Interface

🔹 Benefits:
✅ More Flexible -	         You can extend another class and still implement Runnable
✅ Better for Reusability -	 You’re separating the task (Runnable) from the thread (Thread), which is better design
✅ Supports Thread Pooling - Runnable is commonly used in thread pools, executor services
                             (ExecutorService, Executors.newFixedThreadPool()), etc.
✅ More Object-Oriented	-     Encourages "composition over inheritance" — considered cleaner design

🔹 Limitations:
❌ Slightly More Code -	You need to pass the Runnable to a Thread manually
❌ Can't Directly Use Some Thread Methods -	You need to call Thread.currentThread() if you want the current thread’s name
*/

/* Lifecycle of threads

A thread in Java goes through 5 main states:

1. New - When you create a thread object, it’s in the New state. The thread has been defined, but start method not called yet.

2. Runnable - When start method is called but thread is yet to be picked by cpu scheduler,
              It's in the pool of threads that the OS can choose to run.

3. Running - When the CPU assigns time to the thread, it moves to the Running state. The thread’s run() method starts executing.
             Note: You cannot force a thread into the Running state — the OS decides.

4. Blocked / Waiting / Timed Waiting (intermediate states) -
             Blocked - Waiting for a monitor lock (e.g., trying to enter a synchronized block locked by another thread)
             Waiting -	Waiting indefinitely for another thread to perform an action (join(), wait())
             Timed Waiting -	Waiting for a fixed time (sleep(1000), join(1000), etc.)

5. Terminated (Dead) - The thread has completed its execution, or it was killed due to an error.
                       Once a thread is terminated, it cannot be restarted.*/
