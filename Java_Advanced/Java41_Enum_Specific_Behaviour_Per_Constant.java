package Java_Advanced;

import java.util.IllegalFormatCodePointException;

public class Java41_Enum_Specific_Behaviour_Per_Constant {
    public enum operations{
        ADD{
            @Override
            public int apply(int a, int b){
              return a+b;
            }
        },
        SUBTRACT{
            @Override
            public int apply(int a, int b){
                return a-b;
            }
        },
        MULTIPLY{
            @Override
            public int apply(int a, int b){
                return a*b;
            }
        },
        DIVIDE{
            @Override
            public int apply(int a, int b){
                if (b==0){
                    throw new ArithmeticException("Arith exception");
                }
                return a/b;
            }
        };
        private int a;
        private int b;

        public int apply(int a, int b){
            this.a=a;
            this.b=b;
            return 0;
        }
    }
    public enum Day{
        MONDAY("Workday", true),
        TUESDAY("Workday", true),
        WEDNESDAY("Workday", true),
        SATURDAY("Weekend", false){
            @Override
            public String getActivity() {
                return "Relax for the day";
            }
        },
        SUNDAY("WEEKEND",false){
            @Override
            public String getActivity(){
                return "Go out for the enjoyment";
            }
        };
        private String status;
        private boolean valid;
         Day(String dayStatus, boolean validity){
             this.status=dayStatus;
             this.valid=validity;
         }
         public String getActivity(){
             return "Tired as hell";
         }
    }
    public static void main(String[] args) {
        System.out.println(operations.ADD.apply(5,9));
        System.out.println(operations.SUBTRACT.apply(5,9));
        System.out.println(operations.MULTIPLY.apply(5,9));
        System.out.println(operations.DIVIDE.apply(5,9));

        System.out.println(Day.SUNDAY.getActivity());
        System.out.println(Day.MONDAY.getActivity());
        System.out.println(Day.SATURDAY.getActivity());
        System.out.println(Day.TUESDAY.getActivity());
        System.out.println(Day.WEDNESDAY.getActivity());

    }
}


/*
    1. Enum-specific behavior per constant in Java refers to the ability to define unique behavior for each enum constant by using abstract
       methods or overriding methods directly within the enum. This allows each constant to have its own implementation of a method, making
       enums more flexible and powerful than simple constant lists.

    2. This feature is particularly useful when each enum constant needs to exhibit distinct behavior while still adhering to a common contract.

    -  Understanding Enum-Specific Behavior:

       By default, enum constants are instances of the enum class, and you can enhance them by:

        1. Defining fields and constructors: To store constant-specific data.
        2. Using abstract methods: Each constant must provide its own implementation of the abstract method.
        3. Overriding methods: Individual constants can override methods defined in the enum to provide unique behavior.

       This approach is useful when the enum constants represent different states or types that require distinct logic, but you want to enforce a
       common interface or behavior across all constants, just like we did in above enum operations.

     - Best Practices

           1. Use Abstract Methods for Mandatory Behavior: If every constant must provide its own behavior, use an abstract method to enforce
              implementation.
           2. Provide Default Behavior When Appropriate: Use method overriding for cases where some constants share common behavior, and only a
              few need custom logic.
           3. Keep Implementations Simple: Avoid overly complex logic in enum constants to maintain readability. If the logic is extensive, consider
              delegating to a separate class.
           4. Use Fields for Constant-Specific Data: Store data like codes or descriptions in fields to complement the behavior.
           5. Test Enum Behavior: Write unit tests to verify each constant’s behavior, especially for critical business logic.
           6. Integrate with Spring Boot Carefully: When using enums in JPA or REST APIs, ensure the enum’s toString() or serialization aligns with
              database or API expectations.
 */