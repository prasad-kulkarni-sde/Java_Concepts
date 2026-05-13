package Java_Advanced;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Java40_Enums {
    public enum day{
        MONDAY("Monday"), TUESDAY("Tuesday"), WEDNESDAY("Wednesday"), THURSDAY("Thursday"),
        FRIDAY("Friday"), SATURDAY("Saturday"), SUNDAY("Sunday");  // these constants are public static and final by default


        private String lower;

        public String getLower() {   // we can set the getter
            return lower;
        }

         day(String lower){                  // we can create constructor of enum class, once created, it'll apply to every instance of enum
            this.lower=lower;                // and if instance of any of the day is created, constructor for all the days will be called
            System.out.println("Today is "+lower);
        }

        public void display_name(){                                 // we can make methods, fields and constructors inside the enum
            System.out.println("today is "+ this.name());  // but make sure we made them after defining constants like MONDAY, TUESDAY etc.
        }
        public void display_id(){
            System.out.println("number of today's day is "+this.ordinal());
        }
    }
    public static void main(String[] args) {
        day sunday = day.SUNDAY;
        System.out.println(sunday); /// method 1 to print or get instance from enum

        System.out.println(day.FRIDAY); /// method 2 to print or get instance from enum

        System.out.println(sunday.ordinal());  // if i'm to do SUNDAY.ordinal, it won't work, so variable is required to use enum methods
        // ordinal passes the index at which instance like SUNDAY is stored

        System.out.println(sunday.name().toLowerCase()); // here, sunday.name returns the string SUNDAY as it is getting referred by variable sunday
        // so as it is a string, we can run different string methods just like toString we saw above

        day enum_day = day.valueOf("THURSDAY");
        System.out.println(enum_day);   /// here, if THURDAY exists in enum day, enumday will get printed, otherwise it'll throw exception
                                        // if we made case mistake or spell mistake, it'll throw exception as well eg we wrote THURSDay

        day[] values= day.values();  // so we can get all the elements in enum in an array using values function
        for(day value: values){
            System.out.println(value);
        }

        day.SUNDAY.display_name();   ///one way to call method
        //   sunday.display_name();  another way to call method
        System.out.println(day.WEDNESDAY.getLower());  // we can call the getter

        day.FRIDAY.display_id();  // calling ordinal of instance in enum


        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the day name IN CAPITAL for translation");
        day what_day= day.valueOf(sc.next());

        String answer= switch (what_day){
            case FRIDAY -> "It is Shukrawar";
            case MONDAY -> "It is Somwar";
            case SUNDAY -> "It is Ravivar";
            case SATURDAY -> "It is Shanivar";
            default -> "It is the war I don't know";
        };
        System.out.println(answer);
    }
}

/* What are Enums in Java?

      Enums (short for Enumerations) in Java are a special data type introduced in Java 5 (JDK 1.5) to represent a fixed set of constants. Enums
      are used to define a collection of constants that have a specific meaning in the context of an application. They are implicitly final
      subclasses of java.lang.Enum and are inherently static and final, ensuring they cannot be extended or instantiated beyond the defined
      constants.

      Each constant (e.g., MONDAY, TUESDAY) is an instance of the Day enum. Enums can also have fields, methods, and constructors to enhance
      their functionality.

      - Key Features of Enums

          1. Type-Safe Constants: Enums provide type safety, meaning you cannot assign invalid values to an enum variable.
          2. Immutable: Enum constants are inherently immutable, ensuring their values cannot be changed once defined.
          3. Singletons: Each enum constant is a singleton instance, guaranteeing only one instance per constant exists in the JVM.
          4. Comparable and Serializable: Enums implement Comparable and Serializable interfaces by default, allowing them to be compared
                                          (using compareTo) and serialized.
          5. Custom Methods and Fields: Enums can have fields, constructors, and methods to add behavior.
          6. Built-in Methods: Enums inherit methods from java.lang.Enum, such as name(), ordinal(), values(), and valueOf().

      - Why Use Enums?

         Enums are used when you need to represent a fixed set of related constants, such as:

             Days of the week (MONDAY, TUESDAY, etc.)
             Status codes (SUCCESS, FAILURE, PENDING)
             Roles in an application (ADMIN, USER, GUEST)

      - Benefits:

            1. Readability: Enums make code more readable by using meaningful names instead of arbitrary values (e.g., Day.MONDAY vs. 1).
            2. Type Safety: Prevents invalid values from being assigned.
            3. Maintainability: Centralizes constant definitions, making it easier to update or extend.
            4. Compile-Time Checking: Errors are caught at compile time rather than runtime.
            5. Behavior Encapsulation: Enums can encapsulate behavior (methods) related to the constants.

      - Best Practices for Enums:

           0. Use Enums Instead of Constants: Replace public static final String constants with enums for type safety and clarity.
           1. Use @Enumerated(EnumType.STRING) in JPA: Prefer storing enums as strings in the database to avoid issues with ordinal changes.
           2. Override toString() Sparingly: If you override toString(), ensure it aligns with the enum’s purpose, as name() is often sufficient.
           3. Avoid Overusing Ordinals: Using ordinal() for business logic can be brittle if the enum order changes
           4. Leverage Custom Methods: Add methods to enums to encapsulate behavior, making them more than just constants
           5. Handle Invalid Inputs: When parsing enum values (e.g., from user input), use valueOf() with proper exception handling or custom methods

           */