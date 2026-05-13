package Java_Streams;

import java.util.*;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.stream.Collectors;
import java.lang.System;

public class Streams_05_Collectors {
    public static void main(String[] args) {
        List<Integer> list= new ArrayList<>();
        list.add(7);
        list.add(10);
        list.add(18);
        list.add(45);
        list.add(63);
        list.add(63);

        List<String> list1= new ArrayList<>();
        list1.add("Hitman");
        list1.add("King");
        list1.add("Thala");
        list1.add("Prasad");
        list1.add("God");
        list1.add("Surya");

        // 1. Collecting as a list

        System.out.println(list.stream().filter(x-> x>40).toList());

        // 2. Collecting as a set

        System.out.println(list.stream().filter(x-> x<100 && x>17).collect(Collectors.toSet()));

        // 3. Collecting as a specific collection

        Queue<Integer> linked_queue= list.stream().collect(Collectors.toCollection(()->new LinkedBlockingQueue<>()));

        //4.Joining

        System.out.println(list1.stream().collect(Collectors.joining()));

        ///  5. Summarizing Data

//        System.out.println(list.stream().collect(Collectors.summarizingInt(x->x)));
//        System.out.println(list.stream().collect(Collectors.summarizingInt(x->x)).getMax());
//        System.out.println(list.stream().collect(Collectors.summarizingInt(x->x)).getAverage());
//        System.out.println(list.stream().collect(Collectors.summarizingInt(x->x)).getCount());
//        System.out.println(list.stream().collect(Collectors.summarizingInt(x->x)).getMin());
//        System.out.println(list.stream().collect(Collectors.summarizingInt(x->x)).getSum());

          // another way

        IntSummaryStatistics stats= list.stream().collect(Collectors.summarizingInt(x->x));
          System.out.println(stats.getMax());
          System.out.println(stats.getAverage());
          System.out.println(stats.getCount());
          System.out.println(stats.getMin());
          System.out.println(stats.getSum());


          /// 6. Grouping elements

        System.out.println(list1.stream().collect(Collectors.groupingBy(x->x.length())));

        System.out.println(list1.stream().collect(Collectors.groupingBy(x->x.contains("a"))));

        System.out.println(list1.stream().collect(Collectors.groupingBy(x->x.length(),Collectors.counting())));

       LinkedHashMap<Integer,Long> map= list1.stream()
               .collect(Collectors.groupingBy(x -> x.length(), LinkedHashMap::new, Collectors.counting()));

        System.out.println(map);


           ///  7. Partitioning By

        System.out.println(list1.stream().collect(Collectors.partitioningBy(x->x.length()<=5)));

        System.out.println(list1.stream().collect(Collectors.partitioningBy(x->x.length()<5,Collectors.counting())));

        /// 8. Mapping and Collecting

        System.out.println(list.stream().collect(Collectors.mapping(x-> x*25, Collectors.toList())));


    }
}


/**
 *
 *
 ### Introduction to `collect` and `Collectors` in Java Streams

 In Java Streams (from the `java.util.stream` package, introduced in Java 8), `collect` is a **terminal operation** that performs a mutable reduction on the stream elements, aggregating them into a final result like a collection (e.g., `List`, `Set`, `Map`), a summary object, or a string. It consumes the stream and triggers the pipeline execution. Unlike immutable reductions like `reduce()`, `collect` uses mutable containers (e.g., `ArrayList`) for efficiency, avoiding repeated object creation.

 The `Collectors` class is a utility class providing factory methods to create common `Collector` implementations. A `Collector<T, A, R>` defines how to accumulate elements (`T`) into an intermediate container (`A`) and produce a final result (`R`). You rarely implement `Collector` yourself; instead, use `Collectors` methods.

 `collect` has two main overloads:
 1. `R collect(Collector<? super T, A, R> collector)`: Uses a pre-built collector (most common).
 2. `<R> R collect(Supplier<R> supplier, BiConsumer<R, ? super T> accumulator, BiConsumer<R, R> combiner)`: Custom mutable reduction (for advanced cases).

 These support parallelism: The `combiner` merges partial results from threads in parallel streams.

 #### Basic Usage of `collect`
 Assume imports: `import java.util.*; import java.util.stream.*;`

 - Example with `Collectors.toList()`:
 ```java
 List<String> words = Arrays.asList("apple", "banana", "cherry");
 List<String> result = words.stream()
 .filter(w -> w.startsWith("b"))
 .collect(Collectors.toList());  // ["banana"]
 ```

 - Custom `collect` (equivalent to `toList()`):
 ```java
 List<String> result = words.stream()
 .filter(w -> w.startsWith("b"))
 .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
 ```

 In parallel streams, the `combiner` (e.g., `addAll`) merges lists from threads.

 Now, let's dive into the key methods in `Collectors`, grouped by category. I'll cover function, details (signature, behavior), usage examples, and notes on parallelism/time complexity (O(n) for most, assuming sequential; parallel can reduce wall-clock time).

 ### Collection Collectors
 These collect into standard collections.

 1. **toList()**
 - **Function**: Collects elements into an unmodifiable `List` (backed by `ArrayList`).
 - **Details**: `Collector<T, ?, List<T>>`. No duplicates removed; order preserved if stream is ordered.
 - **Usage**:
 ```java
 List<Integer> evens = Stream.of(1, 2, 3, 4).filter(n -> n % 2 == 0).collect(Collectors.toList());  // [2, 4]
 ```
 - **Notes**: Thread-safe in parallel. Use `toCollection(ArrayList::new)` for mutable/modifiable lists.

 2. **toUnmodifiableList()** (Java 10+)
 - **Function**: Like `toList()`, but explicitly unmodifiable (throws on modification attempts).
 - **Details**: `Collector<T, ?, List<T>>`.
 - **Usage**: Same as `toList()`; emphasizes immutability.
 - **Notes**: Fails if null elements (use `toList()` for nulls).

 3. **toSet()**
 - **Function**: Collects into an unmodifiable `Set` (backed by `HashSet`), removing duplicates.
 - **Details**: `Collector<T, ?, Set<T>>`. No order guarantee.
 - **Usage**:
 ```java
 Set<Integer> unique = Stream.of(1, 2, 2, 3).collect(Collectors.toSet());  // [1, 2, 3] (order may vary)
 ```
 - **Notes**: For ordered sets, use `toCollection(LinkedHashSet::new)`.

 4. **toUnmodifiableSet()** (Java 10+)
 - **Function**: Like `toSet()`, but explicitly unmodifiable.

 5. **toCollection(Supplier<C> collectionFactory)**
 - **Function**: Collects into a custom collection type provided by the supplier.
 - **Details**: `Collector<T, ?, C>`. Flexible for specific implementations.
 - **Usage**:
 ```java
 LinkedList<String> linked = words.stream().collect(Collectors.toCollection(LinkedList::new));  // LinkedList with words
 ```
 - **Notes**: Useful for `PriorityQueue`, `TreeSet`, etc.

 6. **toMap(Function<? super T, ? extends K> keyMapper, Function<? super T, ? extends U> valueMapper)**
 - **Function**: Collects into a `Map<K, U>` (backed by `HashMap`), using mappers for keys/values.
 - **Details**: `Collector<T, ?, Map<K, U>>`. Throws on duplicate keys.
 - **Usage**:
 ```java
 Map<String, Integer> wordLengths = words.stream().collect(Collectors.toMap(w -> w, String::length));  // {"apple":5, "banana":6, "cherry":6}
 ```
 - **Notes**: For handling duplicates, use overload with merge function (e.g., `(old, new) -> new`).

 7. **toMap(Function keyMapper, Function valueMapper, BinaryOperator<U> mergeFunction, Supplier<M> mapSupplier)**
 - **Function**: Like above, but with merge for duplicates and custom map supplier.
 - **Usage**:
 ```java
 Map<String, Integer> merged = Stream.of("a:1", "a:2").collect(Collectors.toMap(s -> s.split(":")[0], s -> Integer.parseInt(s.split(":")[1]), Integer::sum, LinkedHashMap::new));
 // {"a":3}
 ```
 - **Notes**: Merge called on conflicts; supplier for ordered maps.

 8. **toUnmodifiableMap(...)** (Java 10+)
 - **Function**: Like `toMap()`, but unmodifiable map.

 9. **toConcurrentMap(...)**
 - **Function**: Like `toMap()`, but uses thread-safe `ConcurrentHashMap` for parallel streams.
 - **Details**: Overloads similar to `toMap()`.
 - **Usage**: For high-concurrency scenarios.
 - **Notes**: Less efficient in sequential due to synchronization.

 ### Joining Collectors
 For concatenating strings.

 10. **joining()**
 - **Function**: Joins elements into a `String` with no delimiter.
 - **Details**: `Collector<CharSequence, ?, String>`.
 - **Usage**:
 ```java
 String joined = words.stream().collect(Collectors.joining());  // "applebananacherry"
 ```

 11. **joining(CharSequence delimiter)**
 - **Function**: Joins with a delimiter.
 - **Usage**:
 ```java
 String csv = words.stream().collect(Collectors.joining(", "));  // "apple, banana, cherry"
 ```

 12. **joining(CharSequence delimiter, CharSequence prefix, CharSequence suffix)**
 - **Function**: Adds prefix/suffix.
 - **Usage**:
 ```java
 String bracketed = words.stream().collect(Collectors.joining(", ", "[", "]"));  // "[apple, banana, cherry]"
 ```
 - **Notes**: Efficient (uses `StringBuilder`); handles nulls as "null".

 ### Grouping and Partitioning Collectors
 For categorizing elements.

 13. **groupingBy(Function<? super T, ? extends K> classifier)**
 - **Function**: Groups into a `Map<K, List<T>>` by classifier (key extractor).
 - **Details**: `Collector<T, ?, Map<K, List<T>>>`. Lists are modifiable.
 - **Usage**:
 ```java
 Map<Integer, List<String>> byLength = words.stream().collect(Collectors.groupingBy(String::length));
 // {5: ["apple"], 6: ["banana", "cherry"]}
 ```
 - **Notes**: For custom downstream, use overloads (e.g., `groupingBy(classifier, downstream)` like `toSet()`).

 14. **groupingBy(Function classifier, Supplier<M> mapFactory, Collector downstream)**
 - **Function**: Custom map and downstream collector.
 - **Usage**:
 ```java
 Map<Integer, Set<String>> byLengthSet = words.stream().collect(Collectors.groupingBy(String::length, TreeMap::new, Collectors.toSet()));
 // TreeMap with sets
 ```

 15. **groupingByConcurrent(...)**
 - **Function**: Like `groupingBy()`, but with `ConcurrentHashMap` for parallelism.

 16. **partitioningBy(Predicate<? super T> predicate)**
 - **Function**: Partitions into a `Map<Boolean, List<T>>` (true/false keys).
 - **Details**: `Collector<T, ?, Map<Boolean, List<T>>>`.
 - **Usage**:
 ```java
 Map<Boolean, List<String>> partitioned = words.stream().collect(Collectors.partitioningBy(w -> w.length() > 5));
 // {false: ["apple"], true: ["banana", "cherry"]}
 ```
 - **Notes**: Overload with downstream (e.g., `partitioningBy(predicate, toSet())`).

 ### Summarizing and Aggregating Collectors
 For numeric summaries (primitive specializations).

 17. **summarizingInt(ToIntFunction<? super T> mapper)**
 - **Function**: Computes stats (count, sum, min, max, average) into `IntSummaryStatistics`.
 - **Details**: `Collector<T, ?, IntSummaryStatistics>`. Similar for `Long`, `Double`.
 - **Usage**:
 ```java
 IntSummaryStatistics stats = words.stream().collect(Collectors.summarizingInt(String::length));
 System.out.println(stats.getAverage());  // e.g., 5.666...
 ```
 - **Notes**: Efficient single-pass computation.

 18. **summingInt(ToIntFunction mapper)**
 - **Function**: Sums mapped ints, returns `int`.
 - **Details**: `Collector<T, ?, Integer>`. Variants: `summingLong`, `summingDouble`.
 - **Usage**:
 ```java
 int totalLength = words.stream().collect(Collectors.summingInt(String::length));  // 17
 ```

 19. **averagingInt(ToIntFunction mapper)**
 - **Function**: Averages mapped ints, returns `double`.
 - **Details**: `Collector<T, ?, Double>`. Variants for long/double.
 - **Usage**:
 ```java
 double avg = words.stream().collect(Collectors.averagingInt(String::length));  // ~5.666
 ```

 20. **counting()**
 - **Function**: Counts elements, returns `long`.
 - **Details**: `Collector<T, ?, Long>`.
 - **Usage**:
 ```java
 long count = words.stream().collect(Collectors.counting());  // 3
 ```

 21. **maxBy(Comparator<? super T> comparator)**
 - **Function**: Finds max element, returns `Optional<T>`.
 - **Details**: `Collector<T, ?, Optional<T>>`.
 - **Usage**:
 ```java
 Optional<String> longest = words.stream().collect(Collectors.maxBy(Comparator.comparingInt(String::length)));  // Optional["banana"] or "cherry"
 ```

 22. **minBy(Comparator comparator)**
 - **Function**: Like `maxBy()`, for min.

 ### Transforming Collectors
 For nested processing.

 23. **mapping(Function<? super T, ? extends U> mapper, Collector<? super U, A, R> downstream)**
 - **Function**: Applies mapper before downstream collector.
 - **Usage**:
 ```java
 List<Integer> lengths = words.stream().collect(Collectors.mapping(String::length, Collectors.toList()));  // [5, 6, 6]
 ```

 24. **filtering(Predicate<? super T> predicate, Collector<? super T, A, R> downstream)** (Java 9+)
 - **Function**: Filters before downstream.
 - **Usage**: In grouping: `groupingBy(classifier, filtering(p -> p > 0, toList()))`.

 25. **flatMapping(Function<? super T, ? extends Stream<? extends U>> mapper, Collector downstream)** (Java 9+)
 - **Function**: Flat-maps before downstream.

 26. **reducing(BinaryOperator<T> op)**
 - **Function**: Reduces with operator, returns `Optional<T>`.
 - **Details**: Overloads with identity or custom.
 - **Usage**:
 ```java
 Optional<String> reduced = words.stream().collect(Collectors.reducing((a, b) -> a + "-" + b));  // Optional["apple-banana-cherry"]
 ```

 ### Summary
 `collect` and `Collectors` enable flexible aggregation in streams, from simple lists to complex grouped maps with stats. They’re efficient (O(n) time for most) and parallel-friendly, but choose based on needs (e.g., use concurrent variants for heavy parallelism). For custom logic, implement `Collector` or use the three-arg `collect`. As of Java 23 (September 2025), additions like `toUnmodifiable*` (Java 10+) and `teeing` (Java 12+, combines two collectors) enhance usability—e.g., `teeing(summingInt(...), counting(), (sum, count) -> sum / count)` for average.
 */ /// Collect and Collectors Methods