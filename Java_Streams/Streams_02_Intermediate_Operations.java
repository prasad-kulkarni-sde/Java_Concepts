package Java_Streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class Streams_02_Intermediate_Operations {
    public static void main(String[] args) {
        List<Integer> list= new ArrayList<>();
        list.add(45);
        list.add(7);
        list.add(18);
        list.add(333);
        list.add(93);

        List<String> list1= new ArrayList<>();

        list1.add("Hitman");
        list1.add("Thala");
        list1.add("King");
        list1.add("Universe Boss");
        list1.add("Boom");
        list1.add("Boom");
        list1.add("koom");

        /// 1. Filter  -- takes predicate

        System.out.println(list.stream().filter(x-> x%2==0).count());

        System.out.println(list.stream().filter(x-> x%2==1).limit(3).toList());

        ///  2. map   -- takes function

        System.out.println(list.stream().map(x-> x%10).toList());


        System.out.println(list1.stream().map(String::toUpperCase).toList());

        ///  3. sorted

        System.out.println(list.stream().sorted().toList());

        System.out.println(list1.stream().sorted((x,y)->y.length()-x.length()).toList());

        ///  4. distinct

        System.out.println(list1.stream().filter(x->x.contains("om")).distinct().count());

        /// 5. Limit

        System.out.println(Stream.iterate(1,x->x+1).limit(50).toList());

        /// 6 Skip

        System.out.println(Stream.iterate(1,x->x+1).skip(45).limit(100).toList());

        /// 7 Peek

        System.out.println(Stream.iterate(1, x->x*2).limit(10).peek(System.out::println).toList());

        /// 8. Flatmap

        List<List<Integer>> list_of_lists  =Arrays.asList(
                Arrays.asList(5,45),
                Arrays.asList(7,18),
                Arrays.asList(333,93)
        );

        List<Integer> list3= list_of_lists.stream().flatMap(x->x.stream()).toList();
        System.out.println(list3);

        List<Integer> list4= list_of_lists.stream().flatMap(x->x.stream()).map(x-> x*2).toList();
        System.out.println(list4);
    }
}


/**
 Intermediate Operations in Java Streams

 Intermediate operations in Java Streams (part of the java.util.stream package since Java 8) are methods that transform a stream into
 another stream. They are lazy-evaluated, meaning no computation occurs until a terminal operation (like collect() or forEach()) is
 called. This enables optimizations such as fusion (combining operations) and short-circuiting (early termination).

 Operations can be stateless (no memory of previous elements, e.g., filter()) or stateful (require tracking, e.g., distinct()), impacting
 parallelism. Most return Stream<T>, but some return specialized primitive streams (IntStream, LongStream, DoubleStream) to avoid boxing
 overhead.

1.  Filtering and Selection

        1. filter(Predicate<? super T> predicate)

            Function: Produces a new stream with only elements passing the predicate test (boolean condition). Supports short-circuiting
                      with terminals like findFirst().

            Details: Stateless. Lazy, so only evaluates as needed. Example:
                     List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
                      List<Integer> evens = numbers.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());  // [2, 4]

            Primitive variants: IntStream.filter(IntPredicate), etc.
            Time Complexity: O(n) – tests each element once.



2.  Mapping and Transformation

        1. map(Function<? super T, ? extends R> mapper)

            Function: Transforms each element using the function, producing a new stream of results (can change type).

            Details: Stateless. Common for conversions. Example:
                              List<String> words = Arrays.asList("apple", "banana");
                              List<Integer> lengths = words.stream().map(String::length).collect(Collectors.toList());  // [5, 6]

            Primitive: IntStream.map(IntUnaryOperator), etc.

            Time Complexity: O(n) – applies function to each element (assume O(1) per apply).


        2.  mapToInt(ToIntFunction<? super T> mapper) (similar for mapToLong, mapToDouble)

            Function: Maps to a primitive stream (IntStream, etc.), optimizing for numerics.

            Details: Stateless. Avoids autoboxing. Example:
                               int[] lengths = words.stream().mapToInt(String::length).toArray();  // [5, 6]

            Time Complexity: O(n) – same as map().


        3. flatMap(Function<? super T, ? extends Stream<? extends R>> mapper)

            Function: Applies a function producing a stream per element, then flattens all into one stream. Handles nested structures.

            Details: Stateless. Closes inner streams. Example:
                             List<List<Integer>> nested = Arrays.asList(Arrays.asList(1, 2), Arrays.asList(3, 4));
                             List<Integer> flat = nested.stream().flatMap(List::stream).collect(Collectors.toList());  // [1, 2, 3, 4]

            Primitive: flatMapToInt(Function<? super T, ? extends IntStream>), etc.

            Time Complexity: O(n + m), n = input elements, m = total output elements – processes each once.



 Uniqueness and Ordering

 distinct()

 Function: Removes duplicates based on equals() and hashCode().
 Details: Stateful (uses hash set). Order-preserving for ordered streams. Example:
 javaList<Integer> dups = Arrays.asList(1, 2, 2, 3);
 List<Integer> unique = dups.stream().distinct().collect(Collectors.toList());  // [1, 2, 3]
 Primitive: Uses equality for ints/longs/doubles.
 Time Complexity: O(n) time (hashing), O(n) space (worst-case all unique).


 sorted()

 Function: Sorts elements in natural order (requires Comparable<T>).
 Details: Stateful (buffers all). Stable sort. Throws if not comparable. Example:
 javaList<Integer> unsorted = Arrays.asList(3, 1, 2);
 List<Integer> sortedList = unsorted.stream().sorted().collect(Collectors.toList());  // [1, 2, 3]
 Primitive: Natural numeric order.
 Time Complexity: O(n log n) – Timsort-like algorithm, O(n) space.


 sorted(Comparator<? super T> comparator)

 Function: Sorts using a custom comparator.
 Details: Stateful, stable. Example:
 javaList<String> words = Arrays.asList("banana", "apple", "cherry");
 List<String> byLength = words.stream().sorted(Comparator.comparingInt(String::length)).collect(Collectors.toList());  // ["apple", "banana", "cherry"]

 Time Complexity: O(n log n), O(n) space.



 Debugging and Side-Effects

 peek(Consumer<? super T> action)

 Function: Applies a consumer (side-effect like logging) to each element, returning the original stream.
 Details: Stateless, non-interfering. For debugging. Example:
 javaList<Integer> numbers = Arrays.asList(1, 2, 3);
 numbers.stream().filter(n -> n > 1).peek(System.out::println).collect(Collectors.toList());  // Prints 2 and 3
 Primitive: IntStream.peek(IntConsumer), etc.
 Time Complexity: O(n) – adds O(1) action per element.



 Truncation and Skipping

 limit(long maxSize)

 Function: Truncates to at most maxSize elements.
 Details: Stateful for unordered; short-circuits. Negative/zero returns empty. Example:
 javaStream<Integer> infinite = Stream.iterate(1, n -> n + 1);
 List<Integer> first5 = infinite.limit(5).collect(Collectors.toList());  // [1, 2, 3, 4, 5]
 Primitive: Same.
 Time Complexity: O(min(n, maxSize)) – stops early.


 skip(long n)

 Function: Discards first n elements.
 Details: Stateful. If n >= size, empty stream. Example:
 javaList<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
 List<Integer> after2 = numbers.stream().skip(2).collect(Collectors.toList());  // [3, 4, 5]
 Primitive: Same.
 Time Complexity: O(n) – processes all, but skips output for first n.



 Execution Mode (Not Pure Intermediate, but Pipeline-Affecting)

 parallel() / sequential()

 Function: Switches to parallel/sequential execution mode for the pipeline.
 Details: Not transformative, but affects how ops run. Default is sequential. Example:
 javanumbers.stream().parallel().map(n -> n * 2).sequential().collect(Collectors.toList());
 No primitive-specific.
 Time Complexity: O(1) switch, but parallel adds overhead (threading); can make ops like map() O(n/p) wall-time (p=processors), but not guaranteed.



 Additional Primitive-Only Intermediates
 Primitive streams have extras like:

 IntStream.boxed(): Converts to Stream<Integer>. Function: Boxing for object ops. Details: Example IntStream.range(1,4).boxed().collect(...). Time: O(n).
 IntStream.asLongStream() / asDoubleStream(): Widening conversion. Time: O(n).

 For infinite streams (e.g., from generate()), stateful ops like sorted() may OOM or not terminate. Chaining is key: e.g., stream.filter(...).map(...).limit(...). Complexities assume no exceptions; real perf depends on data and JVM.*/