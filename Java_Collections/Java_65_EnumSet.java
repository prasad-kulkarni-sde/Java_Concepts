package Java_Collections;

import java.util.EnumSet;
import java.util.Iterator;
import java.util.Set;

public class Java_65_EnumSet {
    public enum day{
        Monday, Tuesday, Wednesday, Thursday, Friday, Saturday, Sunday;
    }
    public static void main(String[] args) {
        EnumSet<day> set= EnumSet.of(day.Friday,day.Monday,day.Sunday);
        set.add(day.Saturday);
        System.out.println(set.size());
        System.out.println(set.contains(day.Wednesday));
    }
}

/*
       1. EnumSet is a high-performance, memory-efficient Set implementation tailored for enum types. It is designed to work exclusively with
          enums, ensuring that only enum constants defined in a specific enum type can be stored. It provides a compact and fast way to represent
          a set of enum values, leveraging the fixed and known nature of enums.

       - Properties

           1. Enum-Specific: EnumSet can only store enum constants from a single enum type. Attempting to add elements from a different type or
                             non-enum values results in a compile-time error or runtime exception.

           2. No Duplicates: Like all Set implementations, EnumSet does not allow duplicate elements (though this is inherently enforced since
                             enum constants are unique).

           3. Null Elements Not Allowed: EnumSet does not permit null elements, as enum constants are never null.

           4. Highly Efficient: EnumSet is optimized for performance and memory usage, using bit vectors internally for compact storage.

           5. Immutable Elements: Since enum constants are immutable, EnumSet ensures consistent behavior without worrying about element
                                  modifications.

           6. Not Synchronized: EnumSet is not thread-safe. For thread-safe operations, you can use Collections.synchronizedSet(new EnumSet<>()).

           7. Fail-Fast Iterator: The iterator returned by EnumSet is fail-fast, throwing a ConcurrentModificationException if the set is
                                  modified structurally during iteration (except via the iterator's own remove method).

           8. Order Preservation: Elements in an EnumSet are iterated in the order they are declared in the enum type (ordinal order).


----------------------------------------------------------------------------------------------------------------------------------------------

      -  Internal Implementation

              EnumSet is an abstract class with two concrete implementations, chosen based on the size of the enum type:

              1. RegularEnumSet: Used when the enum type has 64 or fewer constants.

                   Internally, it uses a single long value as a bit vector. Each bit in the long represents an enum constant (based on its ordinal
                   value). A bit value of 1 indicates the presence of the corresponding enum constant, and 0 indicates absence.

                   This is extremely memory-efficient, as it can represent up to 64 enum constants in just 8 bytes.


              2. JumboEnumSet: Used when the enum type has more than 64 constants.

                   It uses an array of long values to represent the bit vector, extending the capacity to handle larger enums. The implementation
                    remains efficient but requires more memory than RegularEnumSet.

     -    Key aspects of the internal implementation:

              Bit Vector: The use of bit vectors makes operations like adding, removing, or checking membership extremely fast
                          (typically O(1)) because they are performed using bitwise operations.

              Compact Storage: The bit-based representation ensures minimal memory usage compared to other Set implementations like HashSet
                                or TreeSet.

              Type Safety: The EnumSet is tied to a specific enum type at creation, enforced by the type system, preventing incorrect usage.


 -------------------------------------------------------------------------------------------------------------------------------------

         - Uses of EnumSet

              EnumSet is ideal for scenarios involving enum types where you need:

              Efficient Enum Collections: To store and manipulate subsets of enum constants (e.g., representing a set of permissions or flags).
              Bitwise Operations: To perform operations like union, intersection, or difference on sets of enum values efficiently.
              Type Safety: To ensure that only valid enum constants from a specific enum type are used.
              Compact Representation: When memory efficiency is critical, as EnumSet uses minimal space.
              Clear Semantics: To represent sets of predefined constants, such as days of the week, roles, or states.

        - Example Use Cases:

              Representing a set of days when a store is open (e.g., EnumSet.of(Day.MONDAY, Day.WEDNESDAY, Day.FRIDAY)).
              Managing user permissions (e.g., EnumSet.of(Permission.READ, Permission.WRITE)).
              Storing configuration flags or settings defined as enums.
              Performing set operations like checking if a user has specific roles or combining multiple sets of flags.

------------------------------------------------------------------------------------------------------------------------------------------

Time Complexity

The time complexity of EnumSet operations is highly efficient due to its bit vector implementation:

Add (add): O(1) – Sets a bit in the bit vector using a bitwise OR operation.
Remove (remove): O(1) – Clears a bit in the bit vector using a bitwise AND operation.
Search (contains): O(1) – Checks a bit in the bit vector using a bitwise AND operation.
Size (size): O(1) – Returns the number of set bits (computed efficiently using bit counting).
Iteration: O(n) – Iterates over the set bits, where n is the number of elements in the set (not the total number of enum constants).
Bulk Operations (e.g., addAll, removeAll, retainAll): O(1) for operations involving another EnumSet of the same enum type, as they use bitwise operations (e.g., OR for union, AND for intersection).
Clear (clear): O(1) – Resets the bit vector to zero.

Space Complexity:

O(1) for RegularEnumSet (uses a single long, i.e., 8 bytes).
O(m) for JumboEnumSet, where m is the number of long values needed (ceiling of enum size / 64).


----------------------------------------------------------------------------------------------------------------------------

Key Methods of EnumSet
EnumSet provides static factory methods for creation and inherits standard Set methods:

Static Factory Methods:

EnumSet.of(E e, E... es): Creates an EnumSet with the specified enum constants.
EnumSet.allOf(Class<E> enumClass): Creates an EnumSet containing all constants of the specified enum type.
EnumSet.noneOf(Class<E> enumClass): Creates an empty EnumSet for the specified enum type.
EnumSet.copyOf(EnumSet<E> s): Creates a copy of an existing EnumSet.
EnumSet.complementOf(EnumSet<E> s): Creates an EnumSet containing all enum constants not in the specified set.
EnumSet.range(E from, E to): Creates an EnumSet containing all enum constants between from and to (inclusive) in ordinal order.


Set Methods:

add(E e): Adds an enum constant.
remove(Object o): Removes an enum constant.
contains(Object o): Checks if an enum constant is present.
size(): Returns the number of elements.
clear(): Removes all elements.
addAll(Collection<? extends E>): Adds all elements from another collection.
removeAll(Collection<?>): Removes all elements present in another collection.
retainAll(Collection<?>): Retains only elements present in another collection.*/ // EnumSet