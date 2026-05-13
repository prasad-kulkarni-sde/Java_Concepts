package Java_Threads;

class Counter{
    private int counter=0;
    public  synchronized void  increment(){
        counter++;
    } //------------------------------- used synchronized
    public int getCount(){
        return counter;
    }
}

public class Java20_Threads_Synchronization {
    public static void main(String[] args) throws InterruptedException {
        Counter counter=new Counter();
        Runnable task= ()->{
            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        };
        Thread t1= new Thread(task);
        Thread t2= new Thread(task);
        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println(counter.getCount());
    }
}

/*

     1. Race Condition

           A race condition occurs when multiple threads access shared data concurrently, and at least one thread modifies it,
           leading to unpredictable results. The outcome depends on the timing or order of thread execution, which can vary between
           runs. For example, if two threads try to increment a shared counter simultaneously without protection, the final value
           might be incorrect because one thread's update could overwrite the other's.

     2. Critical Section

           A critical section is a segment of code that accesses shared resources (like variables or objects) and must be executed
           atomically—meaning only one thread can enter it at a time to prevent race conditions. Protecting critical sections
           ensures thread safety by serializing access to shared data.

     3. Intrinsic Synchronization

           It refers to Java's built-in locking mechanism using the synchronized keyword. Every Java object has an associated
           monitor (intrinsic lock), which is automatically acquired and released when entering or exiting a synchronized block
           or method. This is "intrinsic" because it's tied directly to the object itself.

     4. Explicit Synchronization

          It uses explicit lock objects from the java.util.concurrent.locks package, such as ReentrantLock. Unlike intrinsic locks,
          these allow more fine-grained control, like trying to acquire a lock without blocking (tryLock()), locking with timeouts,
          or supporting fair locking policies. Explicit locks must be manually acquired and released (often in a try-finally block
          to ensure release).

      5. Locks

        In Java, a lock is a synchronization mechanism that enforces mutual exclusion—only one thread can hold the lock at a time.

             Intrinsic Locks: As mentioned, every object has one; used via synchronized.

             Explicit Locks: Classes like ReentrantLock provide advanced features. For instance, ReentrantLock allows the same
                             thread to acquire the lock multiple times (reentrancy) without deadlocking itself. Other locks include
                             ReadWriteLock for scenarios where reads can be concurrent but writes need exclusivity.


  - Use of the synchronized Keyword

           The synchronized keyword in Java is used to achieve thread safety by ensuring that only one thread can execute a
           critical section at a time. It can be applied in two ways:

              1. Synchronized Methods: Declare a method as synchronized to lock on the object instance (for instance methods) or
                                       the class (for static methods).

                 Example: public synchronized void increment() { counter++; } – This locks on this (the current object).


              2. Synchronized Blocks: Use a block inside a method to lock on a specific object.

                 Example: synchronized(lockObject) { counter++; } – This allows finer control over what is locked, reducing the
                          scope of synchronization for better performance.

             When a thread enters a synchronized method or block, it acquires the monitor (lock) associated with the object. Other
             threads trying to enter the same synchronized section on the same object will block until the lock is released
             (when the thread exits the section).



   - Pros and Cons of synchronized


Pros:

- Simplicity: Easy to use; no need for manual lock management, reducing boilerplate code and errors like forgetting to release
              a lock.

- Built-in: Part of the Java language, so no external dependencies.

- Reentrancy: Supports reentrant locking— a thread can acquire the same lock multiple times without deadlocking.

- Memory Visibility: Ensures that changes made by one thread are visible to others (happens-before relationship as per Java Memory
                     Model).

- Deadlock Detection: Java's intrinsic locks can be monitored for deadlocks using tools like jstack.

Cons:

- Performance Overhead: Acquiring and releasing locks can be expensive, especially in high-contention scenarios, leading to thread
                      blocking and reduced throughput.

- Limited Flexibility: No support for timeouts, non-blocking tries, or fair queuing (FIFO order for waiting threads). Intrinsic
                       locks are always unfair.

- Coarse-Grained: Synchronizing entire methods can lock more than necessary, causing unnecessary contention.

- Deadlock Risk: If not designed carefully (e.g., nested locks in inconsistent order), it can lead to deadlocks.

- Scalability Issues: In multicore systems, heavy use can limit parallelism since threads may spend time waiting instead of working.

For better performance in complex scenarios, explicit locks like ReentrantLock are often preferred over synchronized. */