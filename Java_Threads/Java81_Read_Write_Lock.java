package Java_Threads;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

class read_write_count{
    private int count=0;
    private final ReadWriteLock lock= new ReentrantReadWriteLock();
    private final Lock readLock= lock.readLock();
    private final Lock writeLock= lock.writeLock();

    public void increment()  {
        try {
            writeLock.lockInterruptibly();
            count++;
            Thread.sleep(10);

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }finally {
            writeLock.unlock();
        }
    }
    public int get_count(){
        try {
            readLock.lockInterruptibly();
            return count;
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }finally {
            readLock.unlock();
        }
    }

}
public class Java81_Read_Write_Lock {
    public static void main(String[] args) throws InterruptedException {
        read_write_count counter= new read_write_count();
        Runnable readTask= new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 10; i++) {
                    System.out.println(Thread.currentThread().getName()+ " read : "+ counter.get_count());
                }
            }
        };
        Runnable writeTask= new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 10; i++) {
                    counter.increment();
                    System.out.println(Thread.currentThread().getName()+" write : incremented");
                }
            }
        };

        Thread t1= new Thread(readTask,"Thread_1");
        Thread t2= new Thread(readTask,"Thread_2");
        Thread t3= new Thread(writeTask,"Thread_3");
        t3.start();
        t1.start();
        t2.start();

        t1.join();
        t2.join();
        t3.join();

    }
}

/*

 2. ReentrantReadWriteLock.ReadLock and ReentrantReadWriteLock.WriteLock

Overview: ReentrantReadWriteLock implements ReadWriteLock (which extends Lock indirectly via its inner classes). It provides two
          locks: a ReadLock (shared) and a WriteLock (exclusive). Multiple threads can hold the read lock simultaneously
           (for reading shared data), but the write lock is exclusive. Both are reentrant.

Get them via ReentrantReadWriteLock rwLock = new ReentrantReadWriteLock(); Lock readLock = rwLock.readLock();
Lock writeLock = rwLock.writeLock();.


Key Features:

Read-Write Separation: Optimizes for read-heavy workloads (e.g., caches or databases) by allowing concurrent reads.

Lock Downgrading: You can acquire a write lock, then a read lock, and release the write lock (downgrade) without releasing the
                  read. Upgrading (read to write) is not directly supported to avoid deadlocks.

Fairness: Like ReentrantLock, can be fair via constructor.


Pros:

Higher concurrency for reads, improving throughput in read-mostly scenarios.
Reentrancy for both locks.


Cons:

More complex to use correctly (e.g., risk of starvation if writers are frequent).
Write lock has priority in unfair mode, which can delay readers.


Additional Methods (via ReadWriteLock):

Lock readLock(): Returns the shared read lock.
Lock writeLock(): Returns the exclusive write lock. */