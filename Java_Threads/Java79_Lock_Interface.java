package Java_Threads;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class bank_account{
    int bank_balance=1000;
    private final Lock lock= new ReentrantLock();

    public void withdraw_balance(int amount){
        try {

            if (lock.tryLock(2026,TimeUnit.MILLISECONDS)) {
                if (bank_balance >= amount) {
                    try {
                        System.out.println(Thread.currentThread().getName() + " is trying to withdraw the amount of Rs. " + amount);
                        Thread.sleep(1996);
                        bank_balance-=amount;
                        System.out.println("Withdrawl completed, remaining balance is : "+bank_balance);

                    } catch (InterruptedException e){ Thread.currentThread().interrupt();}
                    finally {
                        lock.unlock();
                    }
                }
                else System.out.println(Thread.currentThread().getName()+" Insufficient Balance");
            } else{
                System.out.println(Thread.currentThread().getName()+ " Could not acquire lock, will try later...");
            }

        }catch ( Exception e){
            Thread.currentThread().interrupt();
        }
    }
}
public class Java79_Lock_Interface {
    public static void main(String[] args) throws InterruptedException {
        bank_account icici= new bank_account();
        Runnable task= ()-> {
            icici.withdraw_balance(500);
        };
        Thread t1= new Thread(task,"Prasad");
        Thread t2= new Thread(task,"Pia");
        t1.start();
        t2.start();
        t1.join();
        t2.join();


    }
}

/**   1. The Lock interface, introduced in Java 5 as part of the java.util.concurrent.locks package, provides a more flexible
         and powerful alternative to the intrinsic synchronization mechanisms (like the synchronized keyword). It allows for
         explicit control over locking, which can lead to better performance, scalability, and error handling in multithreaded
        applications.

     2. Unlike synchronized, which automatically acquires and releases locks, Lock requires manual management—typically acquiring
        the lock with lock() or similar methods and releasing it with unlock() in a try-finally block to ensure it's always
        released, even if an exception occurs.

     3. The Lock interface is not meant to be implemented directly by users in most cases; instead, you use its implementing
        classes. It supports features like interruptible lock acquisition, non-blocking attempts, timed waits, and fairness
        policies (e.g., FIFO ordering for waiting threads). This makes it suitable for complex concurrency scenarios where
        synchronized might be too rigid or inefficient.

     - Key advantages over synchronized:

          More granular control (e.g., try to acquire without blocking).
          Support for multiple condition variables per lock via newCondition().
          Better diagnostics for debugging deadlocks.
          Potential for higher throughput in low-contention scenarios.

      However, it requires careful usage to avoid issues like forgetting to unlock, which can cause deadlocks or resource leaks.

 ----------------------------------------------------------------------------------------------------------------------------------

 Methods of the Lock Interface

 The Lock interface defines the following abstract methods. All implementations must provide these:


 Method
 Description
 Return Type
 Throws

 void lock()
 Acquires the lock, blocking indefinitely if not available. Commonly used for basic locking.
 void
 None (may throw IllegalMonitorStateException if misused)


 void lockInterruptibly()
 Acquires the lock unless the thread is interrupted. Throws InterruptedException if interrupted while waiting.
 void
 InterruptedException


 boolean tryLock()
 Attempts to acquire the lock immediately without blocking. Returns true if successful, false otherwise.
 boolean
 None


 boolean tryLock(long time, TimeUnit unit)
 Attempts to acquire the lock within the specified timeout. Returns true if acquired, false if timed out.
 boolean
 InterruptedException


 void unlock()
 Releases the lock. Must be called by the thread holding the lock, typically in a finally block.
 void
 IllegalMonitorStateException


 Condition newCondition()
 Returns a new Condition object for thread coordination (e.g., await(), signal()).
 Condition
 UnsupportedOperationException (if not supported)
--------------------------------------------------------------------------------------------------------------------------


 */