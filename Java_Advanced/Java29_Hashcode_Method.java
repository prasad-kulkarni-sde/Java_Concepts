package Java_Advanced;
class hash_practice{
    int a =100;
    int b=500;
    hash_practice(int a, int b){
        this.a=a;
        this.b=b;
        System.out.println(a+b);
    }
    @Override
    public int hashCode(){
        return 111;
    }
}
public class Java29_Hashcode_Method {
    public static void main(String[] args) {
        hash_practice hash= new hash_practice(5,10);
        hash_practice hash1= new hash_practice(5,10);
        System.out.println(hash.hashCode());
        System.out.println(hash1.hashCode());
        String a ="abc";
        String b ="abc";
        System.out.println(a.hashCode());
        System.out.println(b.hashCode());

    }
}

/* Important concept -- which I learned

1. Hashcode is method from object class, object class also contains other methods
2. Hashcode mostly returns unique integer value for objects/variables of non-primitive elements, It’s not guaranteed to be unique;
   hash collisions can happen.
3. Hence, hashcode will return integer value for String, class objects, arrays, but will not return it for int, bool, float
4. It will return hashcode for wrapper class like Integer though
5. If the object is equal, it contains same hashcode, but if hashcode is same, it doesn't guarantee that objects are equal
6. In Object class (default implementation), the hashCode() may be derived from the memory address internally,
   but it’s not guaranteed. Many classes (like String, Integer, etc.) override hashCode() to compute it from the contents rather
   than memory address.
7. When you override equals(), you must also override hashCode() to maintain consistency. Otherwise, hash-based collections
   like HashMap or HashSet won’t work properly.
8.  Use in Hash-based Collections: hashCode() is used to quickly locate the bucket where an object may reside in collections
    like HashMap, HashSet.

9. We can override hashcode method to make sure hashcode is getting generated custom, but it'll  work with classes only. Strings
   and wrapper classes are immutable, hence we cannot set their hashcode to change. Same for arrays.....


Concepts in Grok language -

   The hashCode method in Java is a fundamental method defined in the Object class, which is the root of all classes in Java.
   It is used to generate an integer value (hash code) that represents an object, primarily for use in hash-based data structures
   like HashMap, HashSet, and HashTable. It returns a 32-bit integer that serves as a hash code for the object.

    Purpose: The hash code is used by hash-based collections to efficiently organize and retrieve objects. It acts as a "fingerprint"
    for an object, allowing quick placement and lookup in data structures.

    Usage: Commonly used in HashMap, HashSet, etc., where objects are placed into "buckets" based on their hash code. A good hash
    code improves the performance of these collections by minimizing collisions (when different objects have the same hash code).

    Custom Implementations:
      When you override hashCode in a class, you can define it to return any integer based on the object’s fields, completely
      independent of its memory address. For example, classes like String, Integer, or custom classes typically compute hash
      codes based on their content.

*/