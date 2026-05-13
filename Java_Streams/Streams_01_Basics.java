package Java_Streams;

import java.util.ArrayList;
import java.util.List;
import java.util.function.*;

public class Streams_01_Basics {
    public static void main(String[] args) {

        // Predicate -  Functional Interface (Boolean valued function

        Predicate<Integer> prd= (x)-> x%2==1;
        System.out.println(prd.test(54));

        Predicate<String> str= st-> st.startsWith("and");
        System.out.println(str.test("andjshgd"));

        Predicate<String> str2= st-> st.endsWith("and");
        System.out.println(str.test("andjshgd"));

        Predicate<String> prd2= str.and(str2);
        System.out.println(prd2.test("andojhgdgjand"));

        Predicate<String> prd3= str.or(str2);
        System.out.println(prd3.test("jhgdgjad"));

        // Function

        Function<Integer,Integer> func= (a)-> a / 10;
        func.apply(50);

        Function<Integer,Integer> func2= (a)-> a * 56;
        func2.apply(50);

        Function<String, String> func1= b-> b + func.apply(5654);

        System.out.println(func1.apply("jnjf"));

        System.out.println("and then "+func.andThen(func2).apply(4455));
        System.out.println("compose "+func.compose(func2).apply(4455));

        // Function <Identity>
        Function<Integer,Integer> identity= Function.identity();
        System.out.println(identity.apply(55));

        // Consumer -- returns void
        Consumer <Integer>c1= a -> System.out.println("No. is "+a);
        Consumer <Integer> c2= a -> System.out.println("name is "+a);

        c1.andThen(c2).accept(45);

        // Supplier - takes nothing, returns whatever we want

        Supplier<List<Integer>> sup= () -> {
            List <Integer> list= new ArrayList<>();
            for (int i = 0; i < 10; i++) {
                list.add(i);
            }
            return  list;
        };

        System.out.println(sup.get());

        // BiFunction

        BiFunction<Integer,String,String> bif= (a,b)-> a+b;
        BiFunction<String,Integer,Integer> bif2= (a,b)->a.length()+(b*10);

        System.out.println(bif.apply(45," Hitman"));
        System.out.println(bif2.apply("Hitman",45));

        //BiPredicate

        BiPredicate<Integer,String> bip= (a,b)-> a== b.length();
        BiPredicate<String,String> bip2= (a,b)-> a.contains(b);
        System.out.println(bip.test(45,"Hitman"));
        System.out.println(bip2.test("Hitman","Hit"));

        //BiConsumer

        BiConsumer<Integer,Character> bic= (a,b)-> System.out.println(b-a);
        BiConsumer<String,Character> bic2= (a,b)-> System.out.println(a+b);

        bic.accept(45,'m');
        bic2.accept("Hitma",'n');

        // Unary Operator (Function, but no need to give second parameter in diamond box if they're same e.g <int,int>

        UnaryOperator<Integer> un1= a-> a*a*a;
        UnaryOperator<String> un2= b-> b.substring(0,2);

        System.out.println(un1.apply(3));
        System.out.println(un2.apply("fjhfehih"));

        // Binary Operator (BiFunction, but only need to give one data type if first and second parameter as well return type is same

        BinaryOperator<Integer> bi1= (a,b)-> a%b*10;
        BinaryOperator<String> bi2 = (c,d)-> c.toLowerCase()+ d.toUpperCase();

        System.out.println(bi1.apply(45,7));
        System.out.println(bi2.apply("fkehb","dgawsdu"));













        Predicate<Integer>predicate= (a)->a==10;
        System.out.println(predicate.test(5));

        Function<Integer,Integer>function=(a)->a*10+45;
        System.out.println(function.apply(5));

        Supplier<Integer>supplier= ()-> 5;

        Consumer<Integer>consumer= (a)-> System.out.println(a);


    }
}

/**
 *
 Predicate in Java

 In Java, Predicate is a functional interface defined in the java.util.function package (introduced in Java 8). It represents a function
 that takes a single input argument of a generic type T and returns a boolean value (true or false). Essentially, it's used to test a
 condition on an object and decide whether it satisfies that condition.
 Key Characteristics

 Functional Interface: It has exactly one abstract method, making it suitable for lambda expressions or method references.
 Generic Type: Predicate<T>, where T is the type of the input argument.
 Purpose: Commonly used for filtering, validation, or conditional checks in collections, streams, or other data processing scenarios.

 Methods in Predicate

 1. test(T t) (Abstract Method):

 This is the core method you must implement.
 It evaluates the predicate on the given argument t and returns true if the condition is met, otherwise false.
 Example:
 javaPredicate<String> isLong = s -> s.length() > 5;
 System.out.println(isLong.test("Hello"));  // false
 System.out.println(isLong.test("HelloWorld"));  // true



 2. and(Predicate<? super T> other) (Default Method):

 Returns a composed predicate that represents a logical AND of this predicate and another.
 Short-circuits: If the first predicate returns false, the second isn't evaluated.
 Example:
 javaPredicate<String> isLong = s -> s.length() > 5;
 Predicate<String> startsWithH = s -> s.startsWith("H");
 Predicate<String> combined = isLong.and(startsWithH);
 System.out.println(combined.test("HelloWorld"));  // true (length >5 AND starts with H)
 System.out.println(combined.test("Short"));  // false



3.  or(Predicate<? super T> other) (Default Method):

 Returns a composed predicate that represents a logical OR of this predicate and another.
 Short-circuits: If the first predicate returns true, the second isn't evaluated.
 Example:
 javaPredicate<String> isLong = s -> s.length() > 5;
 Predicate<String> startsWithH = s -> s.startsWith("H");
 Predicate<String> combined = isLong.or(startsWithH);
 System.out.println(combined.test("Hi"));  // true (starts with H, even if short)



4.  negate() (Default Method):

 Returns a predicate that represents the logical negation (NOT) of this predicate.
 Example:
 javaPredicate<String> isLong = s -> s.length() > 5;
 Predicate<String> isShort = isLong.negate();
 System.out.println(isShort.test("Hello"));  // true (NOT >5)



5. isEqual(Object targetRef) (Static Method):

 Returns a predicate that tests if the input is equal to targetRef using Objects.equals().
 Handles null gracefully.
 Example:
 javaPredicate<String> equalsHello = Predicate.isEqual("Hello");
 System.out.println(equalsHello.test("Hello"));  // true
 System.out.println(equalsHello.test(null));  // false (unless targetRef is null)


 - Usage in Streams
 Predicates are heavily used in Java Streams (from java.util.stream) for filtering elements.
 The Stream.filter(Predicate<? super T> predicate) method accepts a Predicate to include only elements that match the condition.  */ ///  Predicate

/**

 Function is another functional interface in java.util.function. It represents a function that accepts one argument of type T and produces
 a result of type R. It's like a transformation or mapping from input to output.

 Key Characteristics

 Functional Interface: One abstract method.
 Generic Types: Function<T, R>, where T is input type, R is output type.
 Purpose: Used for mapping, conversion, or computation on data.

 Methods in Function

 apply(T t) (Abstract Method):

 Applies the function to the input t and returns the result R.
 Example:
 javaFunction<String, Integer> length = s -> s.length();
 System.out.println(length.apply("Hello"));  // 5



 compose(Function<? super V, ? extends T> before) (Default Method):

 Returns a composed function that first applies the before function to the input, then applies this function to the result.
 Order: apply(before.apply(v)).
 Example:
 javaFunction<String, Integer> length = String::length;
 Function<Integer, Integer> doubleIt = i -> i * 2;
 Function<String, Integer> composed = doubleIt.compose(length);  // First length, then double
 System.out.println(composed.apply("Hello"));  // 10 (length 5 * 2)



 andThen(Function<? super R, ? extends V> after) (Default Method):

 Returns a composed function that first applies this function to the input, then applies the after function to the result.
 Order: after.apply(apply(t)).
 Example:
 javaFunction<String, Integer> length = String::length;
 Function<Integer, Integer> doubleIt = i -> i * 2;
 Function<String, Integer> chained = length.andThen(doubleIt);  // First length, then double
 System.out.println(chained.apply("Hello"));  // 10



 identity() (Static Method):

 Returns a function that always returns its input argument unchanged.
 Type: Function<T, T>.
 Useful as a placeholder or in scenarios where no transformation is needed.
 Example:
 javaFunction<String, String> identity = Function.identity();
 System.out.println(identity.apply("Hello"));  // "Hello" (unchanged)


 - Usage in Streams
 Functions are key in Stream operations for transforming data, especially with Stream.map(Function<? super T, ? extends R> mapper),
 which applies the function to each element and returns a new stream with the results. */  /// Function

/**

 Function.identity() in Detail

 As mentioned, Function.identity() is a static method in the Function interface. It returns a Function<T, T> that simply passes through its input without modification. This is equivalent to writing t -> t as a lambda.

 Why Use It?

 Readability: Makes code more explicit when no transformation is intended.
 Placeholders: In APIs requiring a Function, like in collectors or optional mappings.
 Performance: It's a singleton instance, so it's efficient (no new objects created each time).

 Usage Examples Beyond Streams

 In Optional.map: optional.map(Function.identity()) (though redundant, it's sometimes used for consistency).
 In sorting or grouping: E.g., Collectors.groupingBy(Function.identity()) to group by the elements themselves.
 In non-stream contexts: Like in functional programming patterns or when composing functions where one step is a no-op.

 In streams, as shown above, it's particularly handy in collectors to use the stream element as-is for keys or values.*/  //// Function.identity()

/**

    Consumer in Java

Consumer is a functional interface in the java.util.function package. It represents an operation that accepts a single input argument of
 type T and returns no result (void). It's typically used for performing side effects on the input, such as printing, modifying, or
 logging, without producing an output value.

Key Characteristics

Functional Interface: Has one abstract method, ideal for lambdas or method references.
Generic Type: Consumer<T>, where T is the input type.
Purpose: Emphasizes actions that consume data, promoting functional programming with side effects.

Methods in Consumer

1. accept(T t) (Abstract Method):

Performs the operation on the given argument t.
No return value.

        Example:
javaConsumer<String> printer = s -> System.out.println(s);
printer.accept("Hello");  // Prints: Hello


2. andThen(Consumer<? super T> after) (Default Method):

Returns a composed Consumer that performs this operation first, then the after operation.
If an exception occurs in the first, the second isn't executed.

Example:
javaConsumer<String> printer = System.out::println;
Consumer<String> upper = s -> System.out.println(s.toUpperCase());
Consumer<String> combined = printer.andThen(upper);
combined.accept("hello");  // Prints: hello \n HELLO


Usage in Streams
Consumers are commonly used in terminal operations like Stream.forEach(Consumer<? super T> action), which applies the consumer to each element. It's a way to perform actions on stream elements without collecting them.

Example with a list of strings:

javaimport java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

List<String> words = Arrays.asList("apple", "banana", "cherry");
Consumer<String> printer = System.out::println;
words.stream().forEach(printer);  // Prints each word on a new line

Chaining Consumers in Streams:

javaConsumer<String> lengthPrinter = s -> System.out.println(s.length());
words.stream().forEach(printer.andThen(lengthPrinter));
// Prints: apple \n 5 \n banana \n 6 \n etc.


Consumers are useful for debugging streams or integrating with imperative code, but avoid heavy side-effects in parallel streams to prevent thread-safety issues. */ /// Consumer

/**

 Supplier in Java

 Supplier is a functional interface that represents a supplier of results. It takes no arguments and returns a value of type T. It's
 often used to lazily generate or provide values on demand.

 Key Characteristics

 Functional Interface: One abstract method.
 Generic Type: Supplier<T>, where T is the output type.
 Purpose: For creating instances, random values, or deferred computations.

 Methods in Supplier

 get() (Abstract Method):

 Returns a result T.
 Can throw exceptions if computation fails.

 Example:
 javaSupplier<String> greeting = () -> "Hello";
 System.out.println(greeting.get());  // Hello


 Suppliers have no default or static methods beyond the abstract one, keeping it simple.


 Usage in Streams

 Suppliers are used in Stream.generate(Supplier<? extends T> s) to create infinite streams by repeatedly calling the supplier. Combine
 with limit() to make them finite.

 Example generating random numbers:

 javaimport java.util.Random;
 import java.util.function.Supplier;
 import java.util.stream.Stream;

 Supplier<Integer> randomInt = () -> new Random().nextInt(10);
 Stream.generate(randomInt)
 .limit(5)
 .forEach(System.out::println);  // Prints 5 random ints between 0-9


 Suppliers are also used in optionals (e.g., orElseGet(Supplier)) or collectors for default values, indirectly supporting stream pipelines. */ /// Supplier

/**

 1. BiFunction in Java

 BiFunction extends the Function concept to two inputs. It represents a function that accepts two arguments of types T and U and produce
 s a result of type R.

 Key Characteristics

 Functional Interface: One abstract method.
 Generic Types: BiFunction<T, U, R>.
 Purpose: For operations combining two inputs, like merging or computing.

 Methods in BiFunction

 i.apply(T t, U u) (Abstract Method):

 Applies the function to the two arguments and returns R.
 Example:
 javaBiFunction<Integer, Integer, Integer> adder = (a, b) -> a + b;
 System.out.println(adder.apply(3, 4));  // 7


 ii.andThen(Function<? super R, ? extends V> after) (Default Method):

 Composes by applying this BiFunction first, then the after Function to the result.
 Example:
 javaBiFunction<Integer, Integer, Integer> adder = (a, b) -> a + b;
 Function<Integer, Integer> doubler = x -> x * 2;
 BiFunction<Integer, Integer, Integer> combined = adder.andThen(doubler);
 System.out.println(combined.apply(3, 4));  // 14 ( (3+4)*2 )



 Usage in Streams
 BiFunctions appear in reduction operations like Stream.reduce(T identity, BiFunction<U, ? super T, U> accumulator, BinaryOperator<U> combiner) or in collectors (e.g., Collectors.toMap uses them for merge functions).

 Example reducing a stream:
 javaimport java.util.Arrays;
 import java.util.List;
 import java.util.function.BiFunction;

 List<Integer> numbers = Arrays.asList(1, 2, 3);
 BiFunction<Integer, Integer, Integer> accumulator = (sum, n) -> sum + n;
 int total = numbers.stream().reduce(0, accumulator, Integer::sum);  // For parallel, but works sequentially
 // total: 6


 BiFunctions enable custom aggregations in streams.

 --------------------------------------------------------------------------------------------------------------------------------

 BiConsumer in Java

 BiConsumer is like Consumer but for two inputs. It accepts two arguments of types T and U and returns void.

 Key Characteristics

 Functional Interface: One abstract method.
 Generic Types: BiConsumer<T, U>.
 Purpose: Side-effects on two inputs, like map operations.

 Methods in BiConsumer

 i, accept(T t, U u) (Abstract Method):

 Performs the operation on the two arguments.
 Example:
 javaBiConsumer<String, Integer> printer = (s, i) -> System.out.println(s + ": " + i);
 printer.accept("Age", 30);  // Age: 30



 ii. andThen(BiConsumer<? super T, ? super U> after) (Default Method):

 Composes by performing this first, then after.
 Example:
 javaBiConsumer<String, Integer> another = (s, i) -> System.out.println("Doubled: " + (i * 2));
 BiConsumer<String, Integer> combined = printer.andThen(another);
 combined.accept("Age", 30);  // Age: 30 \n Doubled: 60



 Usage in Streams
 BiConsumers are used in collectors, like Collectors.toMap for handling merges, or in forEach on maps derived from streams.

 Example with stream to map:

 import java.util.Map;
 import java.util.function.BiConsumer;
 import java.util.stream.Collectors;

 Map<String, Integer> map = words.stream().collect(Collectors.toMap(w -> w, String::length));
 BiConsumer<String, Integer> mapPrinter = (k, v) -> System.out.println(k + ": " + v);
 map.forEach(mapPrinter);  // Prints each key-value pair


 They're handy for post-stream processing.

 ---------------------------------------------------------------------------------------------------------------------------------

 BiPredicate in Java

 BiPredicate is a two-argument version of Predicate. It tests a condition on two inputs of types T and U, returning a boolean.
 Key Characteristics

 Functional Interface: One abstract method.
 Generic Types: BiPredicate<T, U>.
 Purpose: Binary conditions, like comparisons.

 Methods in BiPredicate

 test(T t, U u) (Abstract Method):

 Evaluates the predicate on the two arguments.
 Example:
 javaBiPredicate<Integer, Integer> isGreater = (a, b) -> a > b;
 System.out.println(isGreater.test(5, 3));  // true


 and(BiPredicate<? super T, ? super U> other) (Default Method):

 Logical AND composition.


 or(BiPredicate<? super T, ? super U> other) (Default Method):

 Logical OR composition.


 negate() (Default Method):

 Logical NOT.


 These are similar to Predicate's methods.

 Usage in Streams
 BiPredicates aren't directly used in core stream methods but can filter paired data (e.g., via map to pairs then filter).

 Example with custom pairing:

import java.util.function.BiPredicate;
 import java.util.stream.IntStream;

 BiPredicate<Integer, Integer> bothEven = (a, b) -> a % 2 == 0 && b % 2 == 0;
 // Hypothetical: Zip two streams and filter
 // (Requires custom zip; Java streams don't have built-in zip)


 Useful in collectors or custom stream logic for relational checks.

 */ /// BiFunction, BiPredicate and BiConsumer

/**

 UnaryOperator in Java

 UnaryOperator is a specialization of Function<T, T>, where input and output are the same type T. It's for unary operations like
 incrementing.

 Key Characteristics

 Functional Interface: Extends Function.
 Generic Type: UnaryOperator<T>.
 Purpose: Type-safe transformations on the same type.

 Methods in UnaryOperator

 Inherits from Function: apply, compose, andThen.

 identity() (Static Method, from Function):

 Returns t -> t.


 Example:

 javaUnaryOperator<Integer> increment = i -> i + 1;
 System.out.println(increment.apply(5));  // 6

 Usage in Streams

 Used in Stream.iterate(T seed, UnaryOperator<T> f) for generating sequences.

 Example:

 import java.util.function.UnaryOperator;
 import java.util.stream.Stream;

 UnaryOperator<Integer> increment = i -> i + 1;
 Stream.iterate(0, increment)
 .limit(5)
 .forEach(System.out::println);  // 0 1 2 3 4


 Also in map for same-type transformations.
 -----------------------------------------------------------------------------------------------------------------------
 BinaryOperator in Java

 BinaryOperator is a specialization of BiFunction<T, T, T>, for binary operations on the same type.
 Key Characteristics

 Functional Interface: Extends BiFunction.
 Generic Type: BinaryOperator<T>.
 Purpose: Reductions like min/max.

 Methods in BinaryOperator

 Inherits from BiFunction: apply, andThen.

 minBy(Comparator<? super T> comparator) (Static Method):

 Returns a BinaryOperator for minimum.


 maxBy(Comparator<? super T> comparator) (Static Method):

 Returns a BinaryOperator for maximum.



 Example:

 javaBinaryOperator<Integer> max = BinaryOperator.maxBy(Integer::compareTo);
 System.out.println(max.apply(3, 5));  // 5

 Usage in Streams
 Central to Stream.reduce(BinaryOperator<T> accumulator) for aggregating.

 Example:

 import java.util.function.BinaryOperator;

 BinaryOperator<Integer> sum = (a, b) -> a + b;
 int total = numbers.stream().reduce(sum).orElse(0);  // 6


 Used in collectors for merging.

 */ /// Unary Operator and Binary Operator