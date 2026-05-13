package Java_Threads;

class mythr extends Thread{
    mythr(String name){
        super(name);
    }
    @Override
     public void run(){
        System.out.println("This is new thread with constructor");
    }
}

class mythr2 extends Thread{
    mythr2(String name){
        super(name);
    }
    @Override
    public void run(){
        System.out.println("This is new thread 2 with constructor");
    }
}

class mythr3 implements Runnable{
    mythr3( String name){
        super();
        System.out.println("Running the method needed.....");
     }
    public void run(){
        System.out.println("This is new runnable with constructor "+ Thread.currentThread().getName());
        /* Thread.currentThread() returns a reference to the thread that is currently executing.
           getName() returns the name of that thread.
           To call getName(), object of class is required, since here, none is created as of now, we use currentThread()
           As getName() is not a static method — it’s an instance method. */
    }
}

public class Java17_Threads_Constructor {
    public static void main(String[] args) {
       mythr myt= new mythr("Prasad");
       myt.start();
       System.out.println(myt.getName());
       System.out.println(myt.threadId());

       mythr2 myt2= new mythr2("Pia");
       myt2.start();
       System.out.println(myt2.getName());
       System.out.println(myt2.threadId());

       mythr3 my= new mythr3("Prasad");
       Thread T5= new Thread(my);
       T5.start();

       Thread T6 = new Thread(my,"Prasad");
       T6.start();
        System.out.println(T6.getName() + T6.threadId());
    }
}

/* Constructor	                  Runs Code From?	 Custom Name?	     Notes
Thread()	                      Override run()	 ❌ No	             Use anonymous class or subclass
Thread(Runnable target)	          target.run()	     ❌ No	             Common for tasks
Thread(String name)	              Override run()	 ✅ Yes	             You name it, but must define behavior
Thread(Runnable target, name)	  target.run()	     ✅ Yes	             Best: define behavior + name for debug */