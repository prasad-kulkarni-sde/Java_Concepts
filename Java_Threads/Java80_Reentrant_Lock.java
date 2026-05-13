package Java_Threads;
import java.util.concurrent.locks.ReentrantLock;

class SafeCounter {
    private int count = 0;
    private final ReentrantLock lock = new ReentrantLock();  // Unfair by default

    public void increment() {
        lock.lock();
        try {
            count++;
        } finally {
            lock.unlock();  // Always in finally to ensure release
        }
    }

    public int getCount() {
        lock.lock();
        try {
            return count;
        } finally {
            lock.unlock();
        }
    }
}
public class Java80_Reentrant_Lock {
    public static void main(String[] args) {
        SafeCounter safe= new SafeCounter();
        Runnable task= ()->{
            safe.increment();
            safe.getCount();
        };
        Thread t1= new Thread(task,"Prasad");
        t1.start();

    }
}

/*if you use lock.lock(), then even if the thread is interrupted while waiting, it will still remain alive and keep waiting
  until it eventually acquires the lock. Interruption won’t break it out of waiting.

👉 To make waiting thread respond to interruption, use lock.lockInterruptibly().

Waiting phase → lock.lock() ignores interruption, lock.lockInterruptibly() reacts to it.

After acquisition → interrupt() does not release the lock. The thread must call unlock() itself.
*/
/* - Implementing Classes of Lock

        The main classes that implement the Lock interface are designed for different use cases. Below, I'll detail the key ones,
        their features, pros/cons, and examples.

           1. ReentrantLock

               Overview: The most widely used implementation of Lock. It's "reentrant," meaning a thread can acquire the lock
                         multiple times without deadlocking itself (e.g., in recursive methods). It supports both fair and unfair
                         locking policies.

               Key Features:

               Fairness: Can be constructed with new ReentrantLock(true) for fair mode (threads wait in FIFO order, reducing
                         starvation but potentially lower throughput) or false (default, unfair for better performance).

               Hold Count: Tracks how many times the lock is held by the current thread (via getHoldCount()).
               Owner Inspection: Methods like isHeldByCurrentThread(), getOwner(), and getQueuedThreads() for debugging.
               Condition Support: Fully supports multiple Condition objects for advanced signaling.


              Pros:

              High flexibility and performance in contended scenarios.
              Easier to avoid deadlocks with timed/interruptible acquires.
              Better scalability than synchronized in some cases.

              Cons:

              Manual unlock required, risking leaks if forgotten.
              Fair mode can introduce overhead.


       - Additional Methods (beyond Lock interface):

             int getHoldCount(): Returns the number of holds by the current thread.
             boolean isFair(): Checks if it's in fair mode.
             boolean isLocked(): Checks if the lock is held by any thread.
             Collection<Thread> getQueuedThreads(): Returns threads waiting to acquire.*/