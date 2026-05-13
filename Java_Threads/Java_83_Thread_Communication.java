package Java_Threads;

class SharedResource{
    private int data;
    private boolean has_data;

    public synchronized void produce(int value){
         while(has_data){
             try{
                 wait();
             } catch (InterruptedException e) {
                 Thread.currentThread().interrupt();
             }
         }
         data=value;
         has_data=true;
        System.out.println("Produced: "+value);
         notify();
    }
    public synchronized int consume(){
        while (!has_data){
            try{
                wait();
            }catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
        }
        has_data=false;
        System.out.println("Consumed: "+data);
        notify();
        return data;

    }
}

class Producer implements Runnable{
    private SharedResource resource;

    public Producer(SharedResource resource){
        this.resource=resource;
    }
    @Override
    public void run(){
        for (int i = 1; i <= 10; i++) {
           resource.produce(i);

        }
    }
}

class consumer implements  Runnable{
    private SharedResource resource;

    public consumer(SharedResource resource){
        this.resource=resource;
    }
    public void run(){
        for (int i = 1; i <=10; i++) {
            int value= resource.consume();

        }
    }
}
public class Java_83_Thread_Communication {
    public static void main(String[] args) {
        SharedResource resource= new SharedResource();
        Thread producerThread= new Thread(new Producer(resource));
        Thread consumerThread= new Thread(new consumer(resource));

        producerThread.start();
        consumerThread.start();


    }
}

/**
*
* ### Thread Communication in Java

Thread communication refers to the mechanisms that allow threads to coordinate and exchange information or signals with each other in a multithreaded environment. In Java, threads often need to communicate to avoid issues like race conditions, ensure proper sequencing of operations, or synchronize on shared resources. The primary way threads communicate is through shared objects (e.g., variables or queues), but for signaling (e.g., "I'm done, you can proceed"), Java provides the `wait()`, `notify()`, and `notifyAll()` methods from the `Object` class.

This is crucial in scenarios like the producer-consumer problem, where one thread (producer) generates data and another (consumer) processes it. Without communication, the consumer might try to consume before data is available, or the producer might overwrite data before it's consumed.

Thread communication relies on monitors (intrinsic locks) and the Java Memory Model for visibility. All communication methods must be called within a synchronized context (e.g., synchronized block or method) to hold the object's monitor; otherwise, they throw `IllegalMonitorStateException`.

#### How Thread Communication Works
Threads communicate by waiting on a shared object's monitor and being notified when conditions change:
1. A thread acquires the lock on a shared object using `synchronized`.
2. If a condition isn't met (e.g., no data available), it calls `wait()` to release the lock and enter a waiting state.
3. Another thread acquires the lock, changes the state (e.g., produces data), and calls `notify()` or `notifyAll()` to signal waiting threads.
4. Signaled threads wake up, re-acquire the lock (competing if necessary), check the condition again, and proceed if met.

This is an implementation of the "monitor pattern." Waking threads don't immediately resume; they must re-acquire the lock, which prevents race conditions.

Key workflow:
- **Waiting Thread**: Enters wait set, releases lock.
- **Notifying Thread**: Signals without releasing its lock immediately.
- **Woken Thread**: Moves to runnable state, waits for lock, then continues.

This ensures atomicity and visibility: Changes are visible due to happens-before relationships (e.g., actions before `notify()` are visible after `wait()` returns).

#### Methods Involved: wait(), notify(), and notifyAll()
These methods are defined in `java.lang.Object`, so every object can act as a monitor for communication.

1. **wait()**:
   - **Signature**: `public final void wait() throws InterruptedException` (overloads: `wait(long timeout)` for timed wait, `wait(long timeout, int nanos)`).
   - **Purpose**: Causes the current thread to wait until notified or interrupted. It releases the lock on the object and adds the thread to the object's wait set.
   - **Behavior**: The thread remains waiting indefinitely (or until timeout) unless `notify()`/`notifyAll()` is called on the same object or the thread is interrupted.
   - **Return**: Returns normally after notification or timeout; throws `InterruptedException` if interrupted while waiting.
   - **Usage Tip**: Always use in a loop to check the condition (due to spurious wakeups—threads can wake without notification).

2. **notify()**:
   - **Signature**: `public final native void notify()`.
   - **Purpose**: Wakes up one arbitrary thread waiting on this object's monitor. If multiple threads are waiting, the choice is implementation-dependent (not necessarily FIFO).
   - **Behavior**: Doesn't release the lock immediately; the woken thread must wait until the notifying thread exits the synchronized section.
   - **Usage**: Efficient when only one thread needs to wake (e.g., single consumer), but can lead to starvation if not careful.

3. **notifyAll()**:
   - **Signature**: `public final native void notifyAll()`.
   - **Purpose**: Wakes up all threads waiting on this object's monitor.
   - **Behavior**: Similar to `notify()`, but signals everyone. Woken threads compete for the lock and re-check conditions.
   - **Usage**: Preferred in scenarios with multiple waiters (e.g., multiple consumers) to avoid missing signals or starvation. Safer but less efficient if many threads wake unnecessarily.

All methods are `final` and `native` (implemented in JVM C code for efficiency).


- **Explanation**:
  - Both methods are synchronized on `this` (the buffer object).
  - `produce()`: Waits if full, adds item, notifies all.
  - `consume()`: Waits if empty, removes item, notifies all.
  - Use `while` loops (not `if`) to re-check conditions after waking (guards against spurious wakeups).
  - `notifyAll()` ensures all threads are signaled, useful if multiple producers/consumers.
- **Output Sample** (varies by timing):
  ```
  Produced: 1
  Consumed: 1
  Buffer empty: Consumer waiting
  Produced: 2
  ...
  ```
  Without wait/notify, it could lead to overflows/underflows.

For multiple consumers, `notifyAll()` prevents scenarios where `notify()` wakes the wrong thread.

#### Important Properties and Best Practices
- **Must Hold Monitor**: Calls to wait/notify/notifyAll must be inside a synchronized block/method on the object; else, `IllegalMonitorStateException`.
- **Spurious Wakeups**: Threads can wake from `wait()` without notification (JVM optimization or platform issues). Always wrap in a loop: `while (!condition) { wait(); }`.
- **Interrupts**: `wait()` can throw `InterruptedException`; handle by restoring interrupt status (e.g., `Thread.currentThread().interrupt()`).
- **No Guarantees on Order**: `notify()` picks arbitrarily; use `notifyAll()` for fairness.
- **Memory Visibility**: Wait/notify establish happens-before: Actions before `notify()` are visible after `wait()` returns.
- **Alternatives**: For modern Java, prefer higher-level constructs like `java.util.concurrent` classes (e.g., `BlockingQueue`, `CountDownLatch`, `CyclicBarrier`, `Semaphore`) over raw wait/notify—they handle details like spurious wakeups and are more readable/less error-prone.
- **Deadlock Risk**: Improper use (e.g., nested waits) can cause deadlocks; always release locks promptly.
- **Performance**: `notifyAll()` can be inefficient with many threads; optimize with conditions or explicit locks (`ReentrantLock` with `Condition` for multiple wait sets).
- **Thread Safety**: Shared objects must be properly synchronized; use `volatile` for simple flags if no lock needed.

In summary, wait/notify form the foundation of thread signaling in Java, but for production code, lean towards concurrent utilities for robustness. If you need more examples or comparisons (e.g., with `Condition`), let me know!**/ /// Thread Communication