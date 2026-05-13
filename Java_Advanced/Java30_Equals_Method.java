package Java_Advanced;

import java.util.Objects;

class equal_method{
    int a;
    int b;
    equal_method(int a, int b){
        this.a=a;
        this.b=b;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o==null )return false;
        if (!(o instanceof equal_method that)) return false;
        return a == that.a && b == that.b;
    }

    @Override
    public int hashCode() {
        return Objects.hash(a, b);
    }
}
public class Java30_Equals_Method {
    public static void main(String[] args) {
        equal_method eql= new equal_method(5,2);
        equal_method eql1= new equal_method(5,2);
       // equal_method eql2= eql1;
        boolean c= eql.equals(eql1);
        System.out.println(c); /* here, even if the content are same, as reference are different, the answer will be false as always
                                    unless we override the equals method which we did above
       boolean d = eql2.equals(eql1);
       System.out.println(d); // it will be true as reference is same */
    }
}

/*
 1. Equals method returns boolean and is used to compare two class objects or non-primitive variables to see whether they're equal
    or not
 2. If objects are from class, their reference are compared and not content, and for other non-primitive types, content is
   compared
 3. We can override this equals method to our preference usually it is done to make sure that contents from same class objects
    matches or not

     - Below are the imp properties for equals :

     ✅ equals() must follow this contract (VERY important):
Reflexive
x.equals(x) must return true.

Symmetric
If x.equals(y) is true, then y.equals(x) must also be true.

Transitive
If x.equals(y) and y.equals(z) are true, then x.equals(z) must also be true.

Consistent
Repeated calls to x.equals(y) must consistently return the same result (unless data changes).

Non-nullity
x.equals(null) must return false — should never throw NullPointerException.

🧠 Bonus Tips
If you override equals(), you MUST override hashCode() too — this is a core rule of Java collections.

== checks for reference equality, not content. Always use .equals() for content comparison.

You can use Objects.equals(a, b) (from java.util.Objects) for null-safe comparisons:*/
