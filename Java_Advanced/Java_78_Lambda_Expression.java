package Java_Advanced;
@FunctionalInterface
interface sound{
    void make_sound();
}
@FunctionalInterface
interface add{
    int sum(int a, int b);
}

@FunctionalInterface
interface string_length{
    int str(String a);
}
public class Java_78_Lambda_Expression {
    public static void main(String[] args) {
        sound music= ()-> System.out.println("meow");
        music.make_sound();

        add ab= (a,b)->  a+b;
        System.out.println(ab.sum(5,17));

        string_length s= a -> {
            System.out.println(a.length()-a.length()*55);
            return a.length();
        };
        s.str("54lsosja");

        string_length n= a -> a.length();

        System.out.println(n.str("54sdssg"));
    }
}

/**🔑 Properties of Lambda Expressions in Java

 Introduced in Java 8

 Part of Java’s functional programming enhancements.

 Syntax

 (parameters) -> expression

 (parameters) -> { statements }

 Anonymous

 Lambda expressions don’t have a name; they are like anonymous methods.

 Concise

 Reduce boilerplate code compared to anonymous inner classes.

 Type Inference

 Compiler can often infer parameter types.
 Example: (a, b) -> a + b infers types from context.

 Return Type Inference

 Return type is automatically inferred from the expression or block.

 Functional Interfaces Only

 Lambdas can be used only where a functional interface (interface with exactly one abstract method) is expected.
 Examples: Runnable, Callable, Comparator, Predicate, Function.

 Closures (Access to Enclosing Scope)

 Lambdas can access effectively final local variables and class members from their enclosing scope.

 No this Shadowing

 Inside a lambda, this refers to the enclosing class instance (unlike anonymous classes, where this refers to the anonymous class itself).

 Serializable Only if Target Interface is Serializable

 A lambda doesn’t become serializable by default.*/