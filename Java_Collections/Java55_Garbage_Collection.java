package Java_Collections;

import java.lang.ref.WeakReference;

class public_class{
    private int a;
    private String name;
    public public_class(int a , String name) {
        this.a=a;
        this.name=name;
    }

    @Override
    public String toString() {
        return "public_class{" +
                "a=" + a +
                ", name='" + name + '\'' +
                '}';

    }
}
public class Java55_Garbage_Collection {
    public static void main(String[] args) {
        public_class pub = new public_class(45,"Hitman");
        System.out.println(pub);
        WeakReference<public_class> pub1= new WeakReference<>(new public_class(18,"Kohli"));
        System.out.println(pub1.get());
        System.gc();
        try {
            Thread.sleep(10000);
        }catch (Exception e){
            System.out.println(e);
        }
        System.out.println(pub1.get());


    }
}
/*

🔹 Garbage Collection in Java

     Java automatically manages memory using Garbage Collection (GC). The Garbage Collector is a background process that frees up
     memory by removing objects that are no longer reachable in the program.

   - How GC works

    1. Object Creation

          When you create an object using new, it is stored in the heap memory.

    2. Reachability Analysis

         The GC checks which objects are still reachable (can be accessed by some reference in the program, directly or
         indirectly). If no reference points to an object, it is considered unreachable. Unreachable objects are eligible
         for garbage collection.

    3. Garbage Collector runs

         JVM automatically decides when to run GC (usually when heap is full or system is under memory pressure). It reclaims
         memory occupied by unreachable objects.

    4. Finalization (optional)

         Before collecting an object, GC may call its finalize() method (deprecated now). This was meant to give objects a
         chance to clean up resources, but it’s unreliable and rarely used.


🔹 Types of References in Java

       Java provides different types of object references in the java.lang.ref package. These influence whether the GC collects
       an object.

      1. Strong Reference (default)

      eg. - String s = new String("Hello");

          As long as a strong reference exists, the object cannot be collected. Most references you create in Java are strong.


      2. Weak Reference

          If an object is only weakly referenced, it can be collected during the next GC cycle. Used in caches
          (so JVM can reclaim memory if needed).


      3. Soft Reference

      eg - SoftReference<String> softStr = new SoftReference<>(new String("Hello"));

          Similar to weak, but GC collects it only when memory is low. Useful for implementing memory-sensitive caches.


     4. Phantom Reference

         The object is already finalized, and only then phantom reference becomes active. Used when you want to run cleanup actions
         after GC actually collects the object.

Always used with a ReferenceQueue.

🔹 System.gc() Method

You can request garbage collection manually by calling:

System.gc();
// or
Runtime.getRuntime().gc();


This suggests to the JVM to run garbage collection.

⚠️ Important: It’s just a request. The JVM may ignore it.

Usually not recommended in production code — JVM manages GC better on its own.

🔹 Summary

Garbage Collector frees memory by removing unreachable objects.

Strong references prevent GC, while weak/soft/phantom references allow GC under different conditions.

System.gc() is a way to request GC, but it’s not guaranteed to run immediately. */