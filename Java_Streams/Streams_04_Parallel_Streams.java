package Java_Streams;

import java.util.List;
import java.util.stream.Stream;

public class Streams_04_Parallel_Streams {
    public static void main(String[] args) {
        long start_time= System.currentTimeMillis();
        List<Integer> list= Stream.iterate(1,x->x+1).limit(20000).toList();
        List<Integer>long_stream= list.parallelStream().map(Streams_04_Parallel_Streams::factorial).toList();
        long end_time= System.currentTimeMillis();
        System.out.println("time taken by parallel stream is : ");
        System.out.println( end_time - start_time);

        start_time= System.currentTimeMillis();
        List<Integer>long_stream1 = list.stream().map(Streams_04_Parallel_Streams::factorial).toList();
         end_time= System.currentTimeMillis();
        System.out.println("time taken by sequential stream is : ");
        System.out.println( end_time - start_time);

    }
    public static int factorial(int a){
        int sum=1;
        for (int i = 2; i <=a ; i++) {
            sum*= i;
        }
        return sum;
    }
}


/**

 Parallel Streams

 Parallel streams divide the data into multiple chunks and process them concurrently using multiple threads, leveraging multi-core
 processors to potentially speed up computations. They use the Fork/Join framework (via ForkJoinPool.commonPool()) to split tasks, execute
 them in parallel, and combine results.

 How to Create:

 Use collection.parallelStream().
 Or, in a pipeline: Call .parallel() on an existing stream to switch to parallel mode.


 Characteristics:

 Multithreaded: Elements are processed in parallel threads (default thread count is processor cores minus one).
 Does not guarantee order: Operations like forEach() may process elements out of order due to concurrency.
 Best for large datasets and CPU-intensive, stateless operations (e.g., computations without side effects).
 Overhead: Thread creation, task splitting, and merging can make it slower for small data or I/O-bound tasks.
 Can be switched back: Use .sequential() in the pipeline to revert.


 /*
 | Aspect             | Sequential Stream                     | Parallel Stream                     | Explicit Sequential       |
 |--------------------|---------------------------------------|-------------------------------------|---------------------------|
 | **Execution Model** | Single-threaded execution.            | Multi-threaded, splits data.        | Overrides parallel mode.  |
 | **Execution Model** | Processes elements one-by-one.        | Uses Fork/Join pool for tasks.      | Forces single-thread.     |

 | **Performance**     | Predictable, no thread overhead.      | Faster for large datasets.          | Same as sequential.       |
 | **Performance**     | Slower for CPU-bound big tasks.       | 2-4x speedup on multi-core.         | No parallelism benefits.  |
 | **Performance**     |                                       | Overhead for small/I/O tasks.       |                           |

 | **Ordering**        | Preserves source order (e.g., List).  | No order unless specified.          | Same as sequential.       |
 | **Ordering**        | forEach() keeps sequence.             | Needs forEachOrdered() for order.   | Maintains source order.   |

 | **Thread Usage**    | Uses one thread (main/caller).        | Uses common pool threads.           | Forces single-thread.     |
 | **Thread Usage**    |                                       | Configurable via system props.      | Overrides prior parallel. |

 | **Use Cases**       | Small datasets, ordered tasks.        | Large, CPU-intensive tasks.         | Switch from parallel.     |
 | **Use Cases**       | I/O-bound or simple operations.       | Stateless ops (e.g., math, filter). | Ordered output in pipeline.|

 | **Overhead/Risks**  | Low overhead, thread-safe.            | High overhead (split/merge).        | Low overhead, controlled. |
 | **Overhead/Risks**  |                                       | Risks race conditions, deadlocks.   | Fine-grained control.     |

 | **Complexity**      | O(n) for most ops, single-thread.     | O(n), wall-clock O(n/p), p=cores.   | Same as sequential.       |
 | **Complexity**      |                                       | Speedup depends on data/op.         |                           |



 Detailed Mechanics of Parallel Streams

 Fork/Join Framework: Parallel streams break the source into subtasks (fork), process them in parallel, and join results. This is
                      efficient for divide-and-conquer algorithms.

 Splitting: The source must be splittable (e.g., arrays split well; linked lists less so).

 Stateful vs Stateless Ops: Stateless (e.g., map()) parallelize easily. Stateful (e.g., distinct(), sorted()) may require buffering,
                            reducing parallelism
 .
 Customization: You can use a custom ForkJoinPool for better control, but the common pool is default.

 Performance Tips:

 Test with real data: Parallel may slow down small streams (e.g., <10,000 elements).
 Avoid side-effects: Use immutable data to prevent concurrency issues.
 Measure: Tools like JMH or simple timing show differences (parallel often faster for sums or reductions on large data).


 Potential Pitfalls and Best Practices

 Non-Determinism: Parallel streams can produce different orders or even results if ops aren't associative (e.g., floating-point sums).

 Resource Consumption: Uses CPU cores; may starve other threads if pool is exhausted.

 Exceptions: Handled via ForkJoinTask; uncaught exceptions propagate.

 When to Avoid Parallel: For ordered results, small data, or non-parallelizable sources (e.g., I/O streams).

 Java Evolution: As of Java 21+ (up to 2025), fundamentals remain, but virtual threads (Project Loom) may influence future concurrency, though streams still use Fork/Join. */ //// Parallel streams

/**

* ### What is the Fork/Join Framework in Java?

The **Fork/Join Framework** is a concurrency framework introduced in Java 7 (part of the `java.util.concurrent` package) designed to simplify parallel programming for tasks that can be broken down into smaller, independent subtasks. It leverages multi-core processors by dividing a large task into smaller subtasks (forking), processing them in parallel across multiple threads, and then combining the results (joining). This is particularly useful for **divide-and-conquer** algorithms, where recursive decomposition of tasks can be efficiently parallelized.

The framework is the backbone of **parallel streams** in Java (since Java 8), enabling operations like `parallelStream().map()` or `parallelStream().reduce()` to utilize multiple CPU cores. It’s built around the **ForkJoinPool**, a specialized thread pool optimized for tasks with recursive splitting and minimal thread-blocking.

### Key Components of Fork/Join

1. **ForkJoinPool**:
   - A thread pool that manages worker threads (typically one per CPU core, configurable via system properties like `-Djava.util.concurrent.ForkJoinPool.common.parallelism`).
   - Uses a work-stealing algorithm: Idle threads "steal" tasks from busy threads’ queues, balancing workload efficiently.
   - Default pool: `ForkJoinPool.commonPool()` is used by parallel streams unless a custom pool is specified.

2. **ForkJoinTask**:
   - An abstract base class for tasks executed in the pool. Subclasses include:
     - **RecursiveTask<V>**: For tasks returning a result (e.g., summing an array).
     - **RecursiveAction**: For tasks with no result (e.g., updating array elements).
   - Tasks support `fork()` (schedule for parallel execution) and `join()` (wait for completion and get result).

3. **Work-Stealing**:
   - Each thread has a double-ended queue (deque) for tasks.
   - If a thread’s queue is empty, it steals tasks from another thread’s queue, reducing contention and idle time.

### How Fork/Join Works

The framework follows a **divide-and-conquer** approach:
1. **Fork**: A large task is split into smaller subtasks (recursively) until they’re small enough to process directly (threshold-based, e.g., array size < 100).
2. **Execute**: Subtasks are assigned to threads in the `ForkJoinPool` for parallel execution.
3. **Join**: Results from subtasks are combined (if applicable) to produce the final result.

Example: Summing a large array.
- Instead of summing sequentially, split the array into halves recursively.
- Each subtask computes a partial sum in parallel.
- Combine partial sums to get the total.

### Usage in Parallel Streams

In Java parallel streams (e.g., `List.parallelStream()`), the Fork/Join Framework is used internally:
- **Source Splitting**: The stream’s source (e.g., a list or array) is split into chunks using a `Spliterator`.
- **Task Distribution**: Operations like `map()` or `filter()` are applied to chunks in parallel by `ForkJoinPool` threads.
- **Combining Results**: For reductions (e.g., `reduce()`, `collect()`), the framework merges partial results using combiners (e.g., `BinaryOperator` for `reduce()`).

Example:
```java
import java.util.Arrays;
import java.util.List;

List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
long sum = numbers.parallelStream()  // Uses ForkJoinPool
                  .mapToLong(i -> i)
                  .sum();  // 15
```
Here, `parallelStream()` splits the list into chunks, processes them in parallel (e.g., summing subsets), and combines results using Fork/Join.

### Fork/Join Example (Explicit Usage)

To illustrate how Fork/Join works outside streams, here’s an example of summing an array using `RecursiveTask`:

```java
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

class SumTask extends RecursiveTask<Long> {
    private final int[] array;
    private final int start, end;
    private static final int THRESHOLD = 100;  // Small enough to compute directly

    SumTask(int[] array, int start, int end) {
        this.array = array;
        this.start = start;
        this.end = end;
    }

    @Override
    protected Long compute() {
        if (end - start <= THRESHOLD) {
            // Direct computation for small arrays
            long sum = 0;
            for (int i = start; i < end; i++) {
                sum += array[i];
            }
            return sum;
        } else {
            // Split task
            int mid = start + (end - start) / 2;
            SumTask left = new SumTask(array, start, mid);
            SumTask right = new SumTask(array, mid, end);
            left.fork();  // Schedule left task
            Long rightResult = right.compute();  // Compute right directly
            Long leftResult = left.join();  // Wait for left result
            return leftResult + rightResult;  // Combine
        }
    }
}

public class ForkJoinExample {
    public static void main(String[] args) {
        int[] array = new int[1000];
        Arrays.fill(array, 1);  // Array of 1s
        ForkJoinPool pool = ForkJoinPool.commonPool();
        long sum = pool.invoke(new SumTask(array, 0, array.length));
        System.out.println("Sum: " + sum);  // Sum: 1000
    }
}
```

### Key Characteristics and Considerations

- **Performance**:
  - **Best for**: CPU-bound tasks (e.g., computations) on large datasets where parallelization overhead is outweighed by speedup.
  - **Speedup**: Ideally O(n/p) wall-clock time (p = processors), but overhead (splitting, merging, thread management) can reduce gains. Sequential streams are O(n).
  - **When to Avoid**: Small datasets (<10,000 elements), I/O-bound tasks (e.g., file reading), or tasks with shared mutable state (risks race conditions).

- **Thread Management**:
  - Uses `ForkJoinPool.commonPool()` by default (shared across parallel streams and Fork/Join tasks).
  - Thread count is typically `Runtime.getRuntime().availableProcessors() - 1`.
  - Customizable: Set `-Djava.util.concurrent.ForkJoinPool.common.parallelism=N`.

- **Splitting Efficiency**:
  - Works best with splittable sources (e.g., arrays, `ArrayList`) due to efficient random access.
  - Less efficient for linked structures (e.g., `LinkedList`) due to poor splitting.

- **Stateless vs Stateful Operations**:
  - Stateless ops (e.g., `map()`, `filter()`) parallelize well.
  - Stateful ops (e.g., `distinct()`, `sorted()`) require coordination, reducing parallelism benefits.

- **Pitfalls**:
  - **Race Conditions**: Avoid shared mutable state (e.g., updating a shared list in `forEach()`).
  - **Order**: Parallel streams don’t guarantee order unless using `forEachOrdered()` or ordered sources.
  - **Overhead**: Forking and joining add latency, making parallel slower for small tasks.
  - **Exceptions**: Handled via `ForkJoinTask`; uncaught exceptions propagate to the caller.

### Fork/Join in Parallel Streams vs Sequential Streams

- **Parallel Streams**:
  - Automatically use Fork/Join to split stream into chunks.
  - Example: `list.parallelStream().map(x -> x * 2)` splits the list, processes chunks in parallel, and merges results.
  - Best for large, CPU-intensive tasks (e.g., summing millions of numbers).
  - Order not preserved unless specified (e.g., `forEachOrdered()`).

- **Sequential Streams**:
  - No Fork/Join; single-threaded, processes elements in order.
  - Example: `list.stream().map(x -> x * 2)` processes one element at a time.
  - Better for small datasets, I/O tasks, or when order matters.

### Time Complexity

- **Sequential**: O(n) for most operations (e.g., `map()`, `reduce()`), as each element is processed once.
- **Parallel with Fork/Join**: Asymptotic O(n), but wall-clock time can approach O(n/p) (p = processors) for stateless ops. Stateful ops (e.g., `distinct()`) may be O(n log n) or require O(n) space. Overhead includes:
  - Splitting: O(log n) for balanced splits (e.g., arrays).
  - Merging: O(log n) for reductions.
  - Thread management: Constant per task but adds up for small tasks.

### Best Practices

- **Use Parallel Streams for**:
  - Large datasets (>10,000 elements).
  - CPU-bound, stateless operations (e.g., mapping, filtering).
  - Splittable sources (arrays, `ArrayList`).

- **Avoid Parallel Streams for**:
  - Small datasets (overhead outweighs benefits).
  - I/O-bound tasks (e.g., database queries, file reads).
  - Shared mutable state (use thread-safe structures or avoid).

- **Explicit Fork/Join**:
  - Use for custom recursive algorithms (e.g., merge sort, tree traversal).
  - Set thresholds carefully (e.g., `THRESHOLD` in example) to balance splitting and computation.

- **Testing**: Measure performance with tools like JMH, as speedup varies by task, data size, and hardware.

### Fork/Join and Java Evolution

As of Java 21+ (up to September 2025), Fork/Join remains the core of parallel streams. Project Loom’s virtual threads (introduced in Java 19, stabilized by 21) don’t directly affect Fork/Join, which is optimized for CPU-bound tasks, not I/O-bound concurrency. However, future stream enhancements may integrate virtual threads for hybrid workloads.

If you have a specific Fork/Join or parallel stream example to analyze, or want to dive deeper into a particular aspect (e.g., work-stealing, custom pools), let me know!**/ /// Fork/Join