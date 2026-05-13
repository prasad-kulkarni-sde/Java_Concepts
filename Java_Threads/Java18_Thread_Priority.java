package Java_Threads;
//-------------------------------------------------------------------- ver1
class thr1 extends Thread{
    public void run(){
        System.out.println("this is class 1");
    }
}
class thr2 extends Thread{
    public void run(){
        System.out.println("this is class 2");
    }
}
class thr3 extends Thread{
    public void run(){
        System.out.println("this is class 3");
    }
}
class thr4 extends Thread{
    public void run(){
        System.out.println("this is class 4");
    }
}
class thr5 extends Thread{
    public void run(){
        System.out.println("this is class 5");
    }
}
//-------------------------------------------------------------------------------------ver 2
class thr6 extends Thread{
     thr6(String name){
        super(name);
    }
    public void run(){
        int i= 45;
        while(i>=0){
            System.out.println("Hello "+ Thread.currentThread().getName());
            i--;
        }
    }
}
//-------------------------------------------------------------------------------------------------------------------------

public class Java18_Thread_Priority {
    public static void main(String[] args) {
                                                     //ver 1
        thr1 th1= new thr1();
        thr2 th2= new thr2();
        thr3 th3= new thr3();
        thr4 th4= new thr4();
        thr5 th5= new thr5();

        th1.setPriority(Thread.MAX_PRIORITY);
        th2.setPriority(Thread.MIN_PRIORITY);
        th4.setPriority(Thread.MAX_PRIORITY);
        th5.setPriority(Thread.MIN_PRIORITY);

        th1.start();
        th2.start();
        th3.start();
        th4.start();
        th5.start();
//-------------------------------------------------------------------------------------------------------------- ver2


        thr6 th6= new thr6("Prasad");
        thr6 th8= new thr6("Pia");
        thr6 th7= new thr6("Anita");
        thr6 th9= new thr6("Pravin");
        thr6 th10= new thr6("Kalu");

        th10.setPriority(Thread.MAX_PRIORITY);
        th8.setPriority(Thread.MIN_PRIORITY);
        th9.setPriority(Thread.MAX_PRIORITY);
        th7.setPriority(Thread.MIN_PRIORITY);

        th6.start();
        th8.start();
        th7.start();
        th10.start();
        th9.start();

    }
}
// Below is explanation for ver 1, ver 2 is correct


/* 1. In the result which I expected th1 and th3 will have priority, I expected wrong, it worked randomly as it was doing before
       turns out Thread priority is only a hint, not a command to the JVM or OS scheduler.

   2. You're setting different priorities using setPriority(), but higher priority threads are not
       guaranteed to run before lower priority threads. This is expected behavior.

   3. Because the scheduler is choosing which thread to run randomly or fairly, not based on your priority setting. We rarely use
      priorities in modern multithreading
 */

