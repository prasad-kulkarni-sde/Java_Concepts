package Java_Streams;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Streams_03_Terminal_Operations {
    public static void main(String[] args) {
       List<Integer> list= new ArrayList<>();
       list.add(55);
       list.add(45);
       list.add(18);

       // 1. Collect

        // list.stream().filter(x->x%5==0).collect(Collectors.toList()); it can be also written as follows
        System.out.println(list.stream().filter(x->x%5==0).toList());

    //  2. For Each

        list.forEach(System.out::println);

        //3. Reduce

        Optional<Integer> opt= list.stream().reduce(Integer::sum);
        System.out.println(opt.get());

        /// 4. Count

        System.out.println(list.stream().filter(x->x%2==0).count());

        /// 5. anyMatch, allMatch, noMatch

        System.out.println(list.stream().anyMatch(x->x/2.0==22.5));
        System.out.println(list.stream().allMatch(y->y>0));
        System.out.println(list.stream().noneMatch(m->m<0));

        ///  6. findFirst, findAny

        System.out.println(list.stream().findAny().get());
        System.out.println(list.stream().findFirst().get());

        /// 7 Min/Max

        System.out.println(list.stream().max((x,y)-> y-x).get());

        System.out.println(list.stream().min((x,y)-> x-y).get());

        ///  8. For Each Ordered

        list.parallelStream().forEach(x-> System.out.print(x+" "));
        System.out.println();
        list.parallelStream().forEachOrdered(x-> System.out.print(x+" "));

    }
}

/**

 Terminal operations in Java Streams (from the java.util.stream package, introduced in Java 8) are methods that trigger the evaluation of
 the stream pipeline. Unlike intermediate operations, they consume the stream and produce a final result (e.g., a collection, primitive
 value, or boolean) or perform a side-effect (e.g., printing). Once a terminal operation is called, the stream is closed and cannot be
 reused.

 These operations are eager: they process the entire pipeline (unless short-circuited). They support parallelism via parallel(), which can reduce wall-clock time but adds overhead. Most are O(n) in time complexity for n elements, assuming sequential execution.

 Below, I detail all terminal operations from Stream<T>, grouped by category. For each:


 Primitive streams (IntStream, LongStream, DoubleStream) have analogous operations, often with primitive returns for efficiency (no boxing). I'll note primitive-specific variants.

 Iteration and Side-Effects

 forEach(Consumer<? super T> action)

 Function: Applies the consumer to each element, performing a side-effect (e.g., printing). No return value; void. In parallel streams, order is not guaranteed.
 Details: Non-short-circuiting. Throws if stream is closed. Example:
 javaList<Integer> numbers = Arrays.asList(1, 2, 3);
 numbers.stream().forEach(System.out::println);  // Prints 1\n2\n3 (order may vary in parallel)
 Primitive: IntStream.forEach(IntConsumer), etc.
 Time Complexity: O(n) – processes each element once.


 forEachOrdered(Consumer<? super T> action)

 Function: Like forEach(), but guarantees encounter order (from source) even in parallel streams.
 Details: May be slower in parallel due to ordering. Example:
 javanumbers.parallelStream().forEachOrdered(System.out::println);  // Always prints 1\n2\n3
 Primitive: Similar.
 Time Complexity: O(n) sequential; O(n) + ordering overhead in parallel.



 Collection and Array Conversion

 toArray()

 Function: Collects elements into an Object[] array.
 Details: Returns Object[]; may need casting. Example:
 javaObject[] arr = numbers.stream().toArray();  // [1, 2, 3] as Object[]
 Primitive: IntStream.toArray() returns int[], etc.
 Time Complexity: O(n) time, O(n) space.


 toArray(IntFunction<A[]> generator)

 Function: Collects into a typed array, using the generator to allocate (e.g., String[]::new).
 Details: Allows type safety. Example:
 javaInteger[] intArr = numbers.stream().toArray(Integer[]::new);  // Typed Integer[]

 Time Complexity: O(n) time, O(n) space.


 collect(Supplier<R> supplier, BiConsumer<R, ? super T> accumulator, BiConsumer<R, R> combiner)

 Function: Mutable reduction: Uses supplier for container, accumulator to add elements, combiner for merging (parallel).
 Details: Flexible for custom collections. Example (custom list):
 javaArrayList<Integer> list = numbers.stream().collect(ArrayList::new, ArrayList::add, ArrayList::addAll);  // [1, 2, 3]
 Primitive: Via boxed streams or custom.
 Time Complexity: O(n) – linear accumulation.


 collect(Collector<? super T, A, R> collector)

 Function: Collects using a Collector (e.g., from Collectors for lists, maps, sums).
 Details: Most common; e.g., Collectors.toList(). Example:
 javaList<Integer> evens = numbers.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());  // [2]
 Primitive: Collectors like Collectors.summingInt().
 Time Complexity: O(n) for most collectors; O(n log n) if sorting/grouping involved.



 Reduction and Aggregation

 reduce(T identity, BinaryOperator<T> accumulator)

 Function: Reduces elements to a single value using accumulator, starting with identity.
 Details: Associative op required for parallel. Example:
 javaint sum = numbers.stream().reduce(0, Integer::sum);  // 6
 Primitive: IntStream.sum() is specialized reduce (returns int).
 Time Complexity: O(n) – folds elements linearly.


 reduce(BinaryOperator<T> accumulator)

 Function: Like above, but no identity; returns Optional<T> (empty if no elements).
 Details: Example:
 javaOptional<Integer> max = numbers.stream().reduce(Integer::max);  // Optional[3]

 Time Complexity: O(n).


 reduce(U identity, BiFunction<U, ? super T, U> accumulator, BinaryOperator combiner)

 Function: Generalized reduce with different result type and combiner for parallel merging.
 Details: Useful for type-changing reductions. Example:
 javaString concatenated = numbers.stream().reduce("", (str, n) -> str + n, String::concat);  // "123"

 Time Complexity: O(n).


 min(Comparator<? super T> comparator)

 Function: Finds the minimum element per comparator.
 Details: Returns Optional<T>. Example:
 javaOptional<Integer> minVal = numbers.stream().min(Integer::compareTo);  // Optional[1]
 Primitive: IntStream.min() returns OptionalInt.
 Time Complexity: O(n) – single pass.


 max(Comparator<? super T> comparator)

 Function: Finds the maximum element.
 Details: Similar to min. Example:
 javaOptional<Integer> maxVal = numbers.stream().max(Integer::compareTo);  // Optional[3]
 Primitive: IntStream.max().
 Time Complexity: O(n).


 count()

 Function: Returns the number of elements as long.
 Details: Efficient; may short-circuit with sized sources. Example:
 javalong size = numbers.stream().count();  // 3
 Primitive: Same.
 Time Complexity: O(1) if source sized (e.g., collections); O(n) otherwise.



 Matching and Finding

 anyMatch(Predicate<? super T> predicate)

 Function: Returns true if any element matches the predicate; short-circuits.
 Details: Example:
 javaboolean hasEven = numbers.stream().anyMatch(n -> n % 2 == 0);  // true
 Primitive: IntStream.anyMatch(IntPredicate).
 Time Complexity: O(1) best (first match), O(n) worst.


 allMatch(Predicate<? super T> predicate)

 Function: Returns true if all elements match; short-circuits on false.
 Details: Example:
 javaboolean allPositive = numbers.stream().allMatch(n -> n > 0);  // true

 Time Complexity: O(1) best (first fail), O(n) worst.


 noneMatch(Predicate<? super T> predicate)

 Function: Returns true if no elements match; short-circuits on match.
 Details: Example:
 javaboolean noZeros = numbers.stream().noneMatch(n -> n == 0);  // true

 Time Complexity: O(1) best, O(n) worst.


 findFirst()

 Function: Returns the first element as Optional<T>; short-circuits.
 Details: Order-dependent. Example:
 javaOptional<Integer> first = numbers.stream().findFirst();  // Optional[1]
 Primitive: IntStream.findFirst() returns OptionalInt.
 Time Complexity: O(1) best (with limit/skip), O(n) worst.


 findAny()

 Function: Returns any element as Optional<T>; short-circuits, may vary in parallel.
 Details: Faster in parallel. Example:
 javaOptional<Integer> any = numbers.parallelStream().findAny();  // Optional[something, e.g., 2]

 Time Complexity: O(1) best, O(n) worst.



 Low-Level Access (Rarely Used as Terminal)

 iterator()

 Function: Returns an Iterator<T> over elements.
 Details: Consumes stream; for legacy integration. Example:
 javaIterator<Integer> it = numbers.stream().iterator();
 while (it.hasNext()) System.out.println(it.next());  // 1 2 3
 Primitive: IntStream.iterator() returns PrimitiveIterator.OfInt.
 Time Complexity: O(n) when iterating.


 spliterator()

 Function: Returns a Spliterator<T> for traversal/splitting (parallel).
 Details: Advanced; consumes stream. Not typically used directly.
 Time Complexity: O(1) to get, O(n) to traverse.



 Primitive-Specific Terminals (e.g., in IntStream)
 These are optimizations:

 sum(): Returns sum as int/long/double. O(n).
 average(): Returns average as OptionalDouble. O(n).
 summaryStatistics(): Returns IntSummaryStatistics (min, max, sum, etc.). O(n).
 Examples: IntStream.range(1, 4).sum();  // 6 */