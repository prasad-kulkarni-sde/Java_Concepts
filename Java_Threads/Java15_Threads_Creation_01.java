package Java_Threads;

class mythread extends Thread{
    public void run(){
        int i = 0;
        while (i < 250) {
            System.out.println("My thread 1 is running");
            i++;}
    }
}
class mythread2 extends Thread{
    public void run() {
        int i = 0;
        while (i < 250) {
            System.out.println("My thread 2 is running");
            i++;
        }
    }
}
     /* Here, I earlier used les_go method instead of run method, just to find out that run is in-built method of threads
          whenever start() method is created, it looks for run and executes any content in it, if no content is found,
          it returns nothing */
public class Java15_Threads_Creation_01 {
    public static void main(String[] args) {
       mythread my1= new mythread();
       mythread2 my2= new mythread2();

       my1.start();  // start method is specific function used to create new thread
       my2.start(); // if start is not called, no new thread will be created, and execution will be done in main() thread
    }
}


/* A thread is the smallest unit of execution in a program. It's like a single path of execution through your code.
 - In Java, a thread: Is a lightweight subprocess, Runs inside a process (your program), Can run independently while
   sharing memory with other threads of the same process.

   Think of a Program Like This:
🏢 Process = Office Building
👨‍💼 Thread = Worker inside the office

   All workers (threads) share the same office space (memory), Each can do their own task, maybe write reports, answer calls, etc.
   They can work simultaneously (parallel) or take turns (concurrent).

  - Types of Threads in Java
     1. Main Thread = The thread that runs when you start a Java program, it runs the main() method.
     2. User Threads = Created by you using Thread or Runnable, JVM waits for these to finish before exiting.
     3. Daemon Threads = Background threads (e.g., garbage collector), JVM does not wait for these to finish.
*/
