package Java_Advanced;

import java.util.ArrayList;
import java.util.List;

public class Java36_Covariance_Invariance_in_Generics {
    public static <T extends Number> Double Returnvalue(ArrayList<T> e) {
        double sum = 0;
        for (T value : e) {
            sum = sum + value.doubleValue();
        }
        return sum;
    }
    /* here as in the above code, if we would've specified bound <Number>, so while creating any array list to use above method, we cannot
        initialize it as <Integer>  and we can only do it as <Number>, to not do this, we can use <T> and extend it
        with Number class */

    /* Another method to achive what we achived above is using wildcards <?>

   public class Java36_Covariance_Invariance_in_Generics {
    public static Double Returnvalue (ArrayList<? extends Number> e){
        double sum=0;
        for (Number value: e){
            sum= sum+ value.doubleValue();
        }
        return sum;
    }*/

    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList();
        list.add(6);
        list.add(45);
        list.add(7);
        System.out.println(Returnvalue(list));

        ArrayList<Double> list1 = new ArrayList();
        list1.add(6.9);
        list1.add(45.0);
        list1.add(7.5);
        System.out.println(Returnvalue(list1));

        ArrayList<Float> list2 = new ArrayList();
        list2.add(6f);
        list2.add(45.6f);
        list2.add(7.22f);
        System.out.println(Returnvalue(list2));

        ArrayList<Number> list3 = new ArrayList();
        list3.add(666);
        list3.add(45.6f);
        list3.add(7.22);
        System.out.println(Returnvalue(list3));

/*1. Generics in Java are invariant and not co-variant, means they do not accept dynamic method dispatch

  2  Eg. If I want to create object of Number reference, I can do it as Number n = new Integer();, here I used dynamic method
     dispatch also known as covariance i.e. a type was requested and more specific type was given.

  3. However, in generics, if I'm to define ArrayList<Number> n= new ArrayList <Integer> ();, it'll be wrong, even though
      Integer is subclass of Number, if I've made reference as ArrayList<Number> n, I'm only expecting new ArrayList <Number> ();

  4. So,we're not allowed to pass specific version of reference as object, and we want object same type as reference.


 🔁 Covariance (Read-only – extends):
        Covariance allows a generic type to be substituted with its subtype using ? extends T.
                It is read-only, meaning you can read values but can’t write to it safely.

                Example: List<? extends Number> can refer to List<Integer> or List<Double>.

🚫 Invariance (Default behavior):
        Invariance means no subtype substitution is allowed — Generic<A> is not compatible with Generic<B>, even if A is a subclass of B.

        Example: List<Integer> is not a subtype of List<Number>.

🔄 Contravariance (Write-only – super):
        Contravariance allows a generic type to be substituted with its supertype using ? super T.
                It is write-focused, meaning you can safely add values of type T or its subtypes.

                Example: List<? super Integer> can refer to List<Number> or List<Object>.

📌 PECS Rule (for choosing wildcards):
        PECS stands for:
        Producer – Extends, Consumer – Super

        Role	Wildcard to Use
        Producer (only read)	? extends T
        Consumer (only write)	? super T

*/
    }
}

