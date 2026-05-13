package Java_Collections;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

public class Java_61_Enum_Maps {
    public enum Day{
        Monday, Tuesday, Wednesday, Thursday, Friday, Saturday, Sunday;
    }
    public static void main(String[] args) {
        Map<Day,String> map = new EnumMap<>(Day.class);
        map.put(Day.Monday,"Monday");
        map.put(Day.Wednesday,"Wednesday");
        map.put(Day.Tuesday,"Tuesday");
        System.out.println(map.get(Day.Monday));

    }
}

/*     1. EnumMap is a specialized implementation of the Map interface in Java, located in the java.util package and introduced in Java 5
          (JDK 1.5). It is designed specifically for use with keys that are enum types, ensuring type safety and high performance for
           enum-based key-value mappings.

       2. Unlike general-purpose maps like HashMap or TreeMap, EnumMap leverages the fixed, known set of enum constants to optimize
          storage and operations, using an array-based implementation internally. It is not thread-safe by default but can be synchronized
          if needed.

       3. EnumMap is particularly efficient because enum constants have a fixed, predictable order and a known size at compile time,
          allowing it to avoid the overhead of hashing (like HashMap) or tree balancing (like TreeMap). It is ideal for scenarios where
          keys are restricted to an enum type and fast access is desired.


       - Internal Working

     EnumMap uses an array-based implementation optimized for enum keys. Here’s a detailed look at how it works internally:

       1. Backing Structure:

            EnumMap uses an array to store values, where the array indices correspond to the ordinal values of the enum constants
            (obtained via Enum.ordinal()).

            Each enum constant has a unique, fixed integer ordinal (starting from 0), assigned in the order of declaration in the enum
            class. For example, for enum Day {MON, TUE, WED}, MON has ordinal 0, TUE has 1, and so on.

            The array size is fixed to the number of constants in the enum type, determined at construction time.
            Key-value pairs are stored such that the value for a given enum key is placed at the array index matching the key’s ordinal.


      2. Key Operations:

            Put: The key’s ordinal is used to index into the array, and the value is stored at that index. No hashing or tree traversal
                 is needed, making it O(1).
            Get: Retrieves the value at the array index corresponding to the key’s ordinal, also O(1).
            Remove: Sets the array slot at the key’s ordinal to null, O(1).
            ContainsKey: Checks if the array slot at the key’s ordinal is non-null, O(1).


      3. Iteration:

            Iteration (e.g., via keySet(), entrySet()) follows the natural order of enum constants (as defined in the enum declaration),
            not insertion order. The iterator traverses the array, skipping null entries, ensuring predictable order based on enum
            ordinals.


     4. Type Safety:

           The enum type is specified at construction (e.g., new EnumMap<Day, Integer>(Day.class)), ensuring only keys of that enum type
           are allowed. This is enforced at compile time, preventing invalid key types.


     5. Concurrency:

          EnumMap is not thread-safe. For concurrent access, wrap it with Collections.synchronizedMap(new EnumMap<>(...)).
          Its fixed-size array makes it lightweight but requires careful synchronization in multi-threaded environments.


     6. Memory Efficiency:

          The array is sized exactly to the number of enum constants, avoiding wasted space.
          No additional overhead for hash tables or tree nodes, unlike HashMap or TreeMap.


    - Use Cases

       EnumMap is ideal when keys are restricted to an enum type, and you need fast, type-safe key-value mappings. Common use cases
       include:


         1. Configuration Mappings: Associating enum constants with configuration values, e.g., mapping Day enums to schedules or tasks
                                    in a calendar app.

         2. State Machines: Representing state transitions in a finite state machine, where states are enums and values are actions or
                            metadata.

         3. Look-Up Tables: Storing constant data for enums, like mapping Status enums (SUCCESS, FAILURE) to error messages or codes in
                            an API.

         4. Role-Based Settings: Mapping user roles (e.g., enum Role {ADMIN, USER, GUEST}) to permissions or settings in an
                                 authorization system.

         5. Event Handling: Associating event types (e.g., enum Event {CLICK, HOVER, SUBMIT}) with handlers or priorities in a
                            UI framework.

         6. Data Aggregation: Counting or summarizing data by enum categories, e.g., mapping Category enums to counts in a report
                              generator.

         7. Game Development: Mapping game states or actions (e.g., enum Action {JUMP, RUN, ATTACK}) to properties like animation
                              frames or scores.

           It’s not suitable for non-enum keys (use HashMap or TreeMap), concurrent access without synchronization
           (use ConcurrentHashMap or ConcurrentSkipListMap), or when key order needs custom sorting beyond enum declaration order.


     - Properties

Properties
Here’s a summary of EnumMap’s key properties:

    Property                         |                       Description
-------------------------------------|--------------------------------------------------------------------------------------------------
     Key Type                        |          Restricted to a single enum type, specified at construction. Ensures type safety.
-------------------------------------|--------------------------------------------------------------------------------------------------
     Ordering                        |          Keys are ordered by their enum declaration order (not insertion order).
-------------------------------------|--------------------------------------------------------------------------------------------------
     Null Handling                   |          Null keys are not allowed (throws NullPointerException). Null values are permitted.
-------------------------------------|--------------------------------------------------------------------------------------------------
     Duplicates                      |          Duplicate keys are not allowed; putting a duplicate overwrites the value.
-------------------------------------|--------------------------------------------------------------------------------------------------
     Thread Safety                   |          Not thread-safe. Use Collections.synchronizedMap(new EnumMap<>(...)) for concurrency.
-------------------------------------|--------------------------------------------------------------------------------------------------
     Time Complexity                 |          O(1) for put, get, remove, containsKey. O(n) for containsValue or iteration over all
                                     |          entries.
-------------------------------------|--------------------------------------------------------------------------------------------------
     Space Complexity                |          O(n) where n is the number of enum constants (fixed array size), minimal overhead.
-------------------------------------|--------------------------------------------------------------------------------------------------
     Iteration                       |          Iterators for keySet(), entrySet(), values() traverse in enum declaration order. Fail-fast,
                                     |          throwing ConcurrentModificationException if modified during iteration.
-------------------------------------|--------------------------------------------------------------------------------------------------
     Interfaces Implemented          |          Map, Cloneable, Serializable.
-------------------------------------|--------------------------------------------------------------------------------------------------
     Backing Structure               |          Array indexed by enum ordinals, no hashing or tree balancing.
-------------------------------------|--------------------------------------------------------------------------------------------------
     Serialization                   |          Serializable for persistence.
-------------------------------------|--------------------------------------------------------------------------------------------------


   - Importance in Java

        EnumMap is a specialized but highly valuable part of the Java Collections Framework due to its efficiency and type safety for
        enum-based keys. Its importance includes:

              - Performance Optimization: O(1) operations for most methods, faster than HashMap (due to no hashing) or TreeMap
                                          (no balancing) for enum keys, making it ideal for small, fixed key sets.

              - Type Safety: Restricting keys to a specific enum type prevents runtime errors, improving code reliability, especially
                             in systems with well-defined categories (e.g., states, roles).

              - Memory Efficiency: The fixed-size array minimizes memory overhead compared to hash tables or trees, critical for
                                   resource-constrained environments like embedded systems or mobile apps.

              - Standardization: As part of the core Java API since Java 5, it integrates seamlessly with enums and other collections,
                                 reducing the need for custom data structures in enum-based applications.

              - Real-World Applications: Used in frameworks like Spring (for enum-based configurations), Android (for mapping UI states),
                                         and libraries like Apache Commons (for enum lookups), enhancing performance in enum-heavy
                                         systems.

              - Educational Value: Demonstrates how specialized data structures can leverage language features (enums) for efficiency,
                                   teaching developers about array-based storage and enum properties.

     */ // EnumMap