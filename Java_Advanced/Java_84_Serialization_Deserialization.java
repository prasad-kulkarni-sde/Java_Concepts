package Java_Advanced;

import java.io.*;
import java.util.EmptyStackException;

public class Java_84_Serialization_Deserialization {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        employee emp1= new employee(1,"Prasad");

        FileOutputStream fos= new FileOutputStream("emp.ser");
        ObjectOutputStream oos= new ObjectOutputStream(fos);
        oos.writeObject(emp1);
        fos.close();
        oos.close();
        System.out.println("Serialization Completed..");

        FileInputStream fis= new FileInputStream("emp.ser");
        ObjectInputStream ois= new ObjectInputStream(fis);
        employee emp2= (employee) ois.readObject();
        System.out.println(emp2);
        fis.close();
        ois.close();

    }
}

class employee implements Serializable{
    private int id;
    private transient static String name;

    public employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return "employee {" +
                "id= " + id +
                ", name= '" + name + '\'' +
                '}';
    }
}

/**

 ### What is Serialization?

 Serialization is the process of converting an object's state (its data, including fields and values) into a format that can be easily stored or transmitted, typically as a byte stream. This is useful for scenarios like:
 - Saving an object's state to a file (persistence).
 - Sending objects over a network (e.g., in distributed systems or remote method invocation).
 - Storing objects in databases or caches.

 The serialized form is platform-independent, meaning you can serialize on one system and deserialize on another, as long as the class definitions match.

 ### What is Deserialization?

 Deserialization is the reverse process: taking the byte stream (from a file, network, etc.) and reconstructing the original object with its state intact. It restores the object to a usable form in memory. However, deserialization can pose security risks if the byte stream comes from an untrusted source, as it might lead to vulnerabilities like arbitrary code execution (e.g., via gadgets in libraries).

 ### Achieving Serialization and Deserialization in Java Using the Serializable Interface

 In Java, serialization is handled through the `java.io.Serializable` interface, which is a marker interface (it has no methods to implement). By implementing it, you indicate that instances of your class can be serialized.

 #### Step 1: Make Your Class Serializable
 - Implement `Serializable` in your class.
 - Optionally, define a `serialVersionUID` (a `long` constant) to control versioning. If not specified, Java generates one automatically based on the class structure. Mismatches in UID during deserialization can throw `InvalidClassException`.

 Example class:
 ```java
 import java.io.Serializable;

 public class Person implements Serializable {
 private static final long serialVersionUID = 1L;  // Recommended for version control

 private String name;
 private int age;
 private transient String password;  // 'transient' fields are not serialized

 public Person(String name, int age, String password) {
 this.name = name;
 this.age = age;
 this.password = password;
 }

 // Getters and setters (omitted for brevity)

 @Override
 public String toString() {
 return "Person{name='" + name + "', age=" + age + ", password='" + password + "'}";
 }
 }
 ```

 - Notes:
 - Use `transient` keyword for fields you don't want serialized (e.g., sensitive data like passwords or temporary states).
 - If your class has non-serializable fields (e.g., custom objects), those nested objects must also implement `Serializable`, or you'll get a `NotSerializableException`.

 #### Step 2: Serialize an Object
 Use `ObjectOutputStream` to write the object to a stream (e.g., a file).

 Example code:
 ```java
 import java.io.FileOutputStream;
 import java.io.IOException;
 import java.io.ObjectOutputStream;

 public class SerializeExample {
 public static void main(String[] args) {
 Person person = new Person("Alice", 30, "secret123");

 try (FileOutputStream fileOut = new FileOutputStream("person.ser");
 ObjectOutputStream out = new ObjectOutputStream(fileOut)) {
 out.writeObject(person);
 System.out.println("Serialized data is saved in person.ser");
 } catch (IOException e) {
 e.printStackTrace();
 }
 }
 }
 ```

 - This creates a file `person.ser` containing the byte stream.
 - Handle `IOException` for file-related errors.

 #### Step 3: Deserialize an Object
 Use `ObjectInputStream` to read the object from the stream.

 Example code:
 ```java
 import java.io.FileInputStream;
 import java.io.IOException;
 import java.io.ObjectInputStream;

 public class DeserializeExample {
 public static void main(String[] args) {
 Person person = null;

 try (FileInputStream fileIn = new FileInputStream("person.ser");
 ObjectInputStream in = new ObjectInputStream(fileIn)) {
 person = (Person) in.readObject();
 System.out.println("Deserialized Person: " + person);
 } catch (IOException e) {
 e.printStackTrace();
 } catch (ClassNotFoundException e) {
 System.out.println("Person class not found");
 e.printStackTrace();
 }
 }
 }
 ```

 - Output might look like: `Deserialized Person: Person{name='Alice', age=30, password='null'}`
 - Note: The `transient` password field is `null` after deserialization.
 - Handle `IOException` and `ClassNotFoundException` (if the class isn't available during deserialization).

 #### Advanced Considerations
 - **Custom Serialization**: Override `writeObject(ObjectOutputStream out)` and `readObject(ObjectInputStream in)` methods in your class for custom logic (e.g., encrypting fields).
 - **Externalizable Interface**: For more control, use `Externalizable` instead of `Serializable`. It requires implementing `writeExternal` and `readExternal` methods.
 - **Security**: Avoid deserializing untrusted data. Use allow-lists or libraries like Jackson/JSON for safer alternatives.
 - **Performance**: Serialization can be slow for large objects; consider alternatives like JSON/XML for interoperability.

 This is the standard way in Java's built-in API. For more complex scenarios, libraries like Gson or Kryo offer additional features.

 */