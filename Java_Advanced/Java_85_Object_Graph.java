package Java_Advanced;

import java.io.*;

class teacher implements Serializable{
    private String name;
    private int id;
    private student Student;

    public teacher(String name, int id, student Student) {
        this.name = name;
        this.id = id;
        this.Student= Student;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }
    public student getStudent(){
        return Student;
    }

    @Override
    public String toString() {
        return "teacher {" +
                "name = '" + getName() + '\'' +
                ", id = " + getId() +
                ", Student's name is = " + getStudent().getName() +
                ", Student id is = "+ getStudent().getRoll_no()+
                " }";
    }
}

public class Java_85_Object_Graph {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        student Student= new student(21,"Prasad");
        teacher Teacher= new teacher("Tai",1,Student);

        ObjectOutputStream oos= new ObjectOutputStream(new FileOutputStream("student.ser"));
        oos.writeObject(Teacher);

        ObjectInputStream ois= new ObjectInputStream(new FileInputStream("student.ser"));
        teacher teacher1= (teacher) ois.readObject();
        System.out.println(teacher1);



    }
}

class student implements Serializable {
    private int roll_no;
    private String name;

    public student(int roll_no, String name) {
        this.roll_no = roll_no;
        this.name = name;
    }

    public int getRoll_no() {
        return roll_no;
    }

    public String getName() {
        return name;
    }
}

/**
 *
 * ### What is an Object Graph in Java?
 *
 * An **object graph** in Java refers to the complete set of objects that are reachable from a given object, including the object itself and all objects it references, directly or indirectly, through its fields. This includes:
 * - The object’s instance variables (fields).
 * - Any objects those fields reference.
 * - Objects referenced by those objects, recursively.
 *
 * For example, if you have a `Person` object that contains a reference to an `Address` object, and the `Address` object contains a reference to a `City` object, the object graph includes the `Person`, `Address`, and `City` objects.
 *
 * ### Why Must All Classes in the Object Graph Be Serializable?
 *
 * When you serialize an object in Java using the `Serializable` interface, the serialization process attempts to convert the entire **object graph** into a byte stream. This means every object in the graph must be serializable to ensure the process completes successfully. Here’s why:
 *
 * 1. **Complete State Preservation**:
 *    - Serialization aims to capture the full state of an object, including all referenced objects, so it can be reconstructed later during deserialization.
 *    - If any object in the graph is not serializable (i.e., its class does not implement `Serializable`), the serialization process will throw a `NotSerializableException`, as Java cannot convert that object into a byte stream.
 *
 * 2. **Consistency and Integrity**:
 *    - The object graph represents the relationships between objects. If some objects in the graph are not serializable, the deserialized object would be incomplete or inconsistent, leading to potential runtime issues (e.g., null references or missing data).
 *
 * 3. **Recursive Nature of Serialization**:
 *    - Java’s serialization mechanism recursively traverses the object graph, serializing each object it encounters. If a non-serializable object is found, the process cannot proceed, as there’s no way to represent that object’s state in the byte stream.
 *
 * ### Example to Illustrate
 *
 * Consider the following classes:
 * ```java
 * import java.io.Serializable;
 *
 * class City implements Serializable {
 *     private static final long serialVersionUID = 1L;
 *     private String name;
 *
 *     public City(String name) {
 *         this.name = name;
 *     }
 *
 *     @Override
 *     public String toString() {
 *         return "City{name='" + name + "'}";
 *     }
 * }
 *
 * class Address implements Serializable {
 *     private static final long serialVersionUID = 1L;
 *     private String street;
 *     private City city;
 *
 *     public Address(String street, City city) {
 *         this.street = street;
 *         this.city = city;
 *     }
 *
 *     @Override
 *     public String toString() {
 *         return "Address{street='" + street + "', city=" + city + "}";
 *     }
 * }
 *
 * class Person implements Serializable {
 *     private static final long serialVersionUID = 1L;
 *     private String name;
 *     private Address address;
 *
 *     public Person(String name, Address address) {
 *         this.name = name;
 *         this.address = address;
 *     }
 *
 *     @Override
 *     public String toString() {
 *         return "Person{name='" + name + "', address=" + address + "}";
 *     }
 * }
 * ```
 *
 * Here, the object graph for a `Person` instance includes:
 * - The `Person` object.
 * - The `Address` object referenced by `Person`.
 * - The `City` object referenced by `Address`.
 *
 * When you serialize a `Person` object:
 * ```java
 * import java.io.FileOutputStream;
 * import java.io.IOException;
 * import java.io.ObjectOutputStream;
 *
 * public class SerializeExample {
 *     public static void main(String[] args) {
 *         City city = new City("New York");
 *         Address address = new Address("123 Main St", city);
 *         Person person = new Person("Alice", address);
 *
 *         try (FileOutputStream fileOut = new FileOutputStream("person.ser");
 *              ObjectOutputStream out = new ObjectOutputStream(fileOut)) {
 *             out.writeObject(person);
 *             System.out.println("Serialized data is saved in person.ser");
 *         } catch (IOException e) {
 *             e.printStackTrace();
 *         }
 *     }
 * }
 * ```
 *
 * ### What Happens if a Class in the Object Graph is Not Serializable?
 *
 * If, for example, the `City` class does **not** implement `Serializable`:
 * ```java
 * class City {  // No Serializable interface
 *     private String name;
 *     public City(String name) {
 *         this.name = name;
 *     }
 * }
 * ```
 *
 * Attempting to serialize the `Person` object will throw a `NotSerializableException` because the serialization process encounters the non-serializable `City` object in the object graph.
 *
 * ### How to Handle Non-Serializable Objects in the Object Graph
 *
 * If some objects in the graph cannot or should not be serialized, you have a few options:
 * 1. **Use `transient` Keyword**:
 *    - Mark non-serializable fields as `transient`. These fields will be ignored during serialization and set to `null` (or their default value) during deserialization.
 *    - Example:
 *      ```java:disable-run
 *      class Person implements Serializable {
 *          private String name;
 *          private transient Address address;  // Not serialized
 *          // ...
 *      }
 *      ```
 *    - Downside: You lose the state of the `transient` field, which may affect the object’s integrity.
 *
 * 2. **Custom Serialization**:
 *    - Override `writeObject` and `readObject` to customize how fields are serialized/deserialized.
 *    - Example:
 *      ```java
 *      private void writeObject(ObjectOutputStream out) throws IOException {
 *          out.defaultWriteObject();  // Serialize non-transient fields
 *          // Custom logic for non-serializable fields
 *      }
 *
 *      private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
 *          in.defaultReadObject();  // Deserialize non-transient fields
 *          // Custom logic to reconstruct non-serializable fields
 *      }
 *      ```
 *
 * 3. **Use `Externalizable`**:
 *    - Implement the `Externalizable` interface instead of `Serializable` for complete control over serialization and deserialization. You define exactly what gets serialized in `writeExternal` and restored in `readExternal`.
 *
 * 4. **Make All Classes Serializable**:
 *    - Ensure every class in the object graph implements `Serializable`. This is the simplest approach but may not always be feasible (e.g., if you’re using third-party classes that don’t implement `Serializable`).
 *
 * ### Why Require Serialization for the Entire Object Graph?
 *
 * Requiring all classes in the object graph to be serializable ensures:
 * - **Data Integrity**: The entire state of the object, including its relationships, is preserved.
 * - **Consistency Across Platforms**: The serialized byte stream can be deserialized on any JVM with compatible class definitions.
 * - **Avoid Runtime Errors**: Prevents unexpected `NotSerializableException` during serialization.
 *
 * ### Best Practices
 * - Always define `serialVersionUID` to avoid versioning issues.
 * - Be cautious with `transient` fields, as they may require manual reinitialization after deserialization.
 * - Avoid serializing sensitive data or use custom serialization to encrypt it.
 * - For security, consider using alternatives like JSON (e.g., with Jackson or Gson) for serialization, especially when dealing with untrusted data sources, as Java’s default serialization can be vulnerable to attacks.
 *
 * This requirement for the entire object graph to be serializable is a core aspect of Java’s serialization mechanism, ensuring robust and consistent state transfer.
 * ```*/ ///  What is an Object Graph in Java?

/**
 *
 * ⚙️ What if You Mark That Field as transient?
 *
 * Now let’s modify:
 *
 * class A implements Serializable {
 *     private transient B obj;
 * }
 *
 *
 * Now the serialization will work, but with a catch ⛔
 *
 * When you deserialize:
 *
 * A a2 = (A) ois.readObject();
 * System.out.println(a2.obj); // ← will print null
 *
 *
 * Because transient means:
 *
 * “Skip this field during serialization.”
 *
 * So, the reference to B is lost — it becomes null after deserialization.
 *
 * 🔍 In summary:
 * Case	What Happens
 * B not Serializable, and field not transient	❌ NotSerializableException
 * B not Serializable, and field transient	✅ Works, but field = null after deserialization
 * B implements Serializable	✅ Works perfectly; object graph fully preserved
 * 🧩 Why This Rule Exists
 *
 * Serialization is a recursive process:
 *
 * The JVM must be able to write every referenced object in the object graph into bytes.
 *
 * If even one object in that graph isn’t serializable, it can’t guarantee a complete state restoration.
 *
 * So marking a field as transient is basically you telling Java:
 *
 * “Ignore this non-serializable part — I don’t need it saved.”
 *
 * 🧠 Example Code Demonstration
 * import java.io.*;
 *
 * class B {
 *     int id = 101;
 * }
 *
 * class A implements Serializable {
 *     String name = "Test";
 *     transient B b = new B(); // transient reference
 * }
 *
 * public class Test {
 *     public static void main(String[] args) throws Exception {
 *         A a1 = new A();
 *         ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("data.ser"));
 *         oos.writeObject(a1);
 *         oos.close();
 *
 *         ObjectInputStream ois = new ObjectInputStream(new FileInputStream("data.ser"));
 *         A a2 = (A) ois.readObject();
 *         ois.close();
 *
 *         System.out.println(a2.name); // Test
 *         System.out.println(a2.b);    // null (because transient)
 *     }
 * }
 *
 * 🧩 TL;DR
 * Field Type	Serializable?	Transient?	Works?	Value After Deserialization
 * Serializable	No	No	❌	Exception
 * Serializable	No	Yes	✅	null
 * Serializable	Yes	Doesn’t matter	✅	Preserved*/  /// What if we Mark That Field as transient?