package Java_Advanced;

import java.io.*;
import java.util.Base64;

class master implements Serializable{
    private transient String food;
    private int water;

    public master(String food, int water) {
        this.food = food;
        this.water = water;
    }

    public int getWater() {
        return water;
    }

    public String getFood() {
        return food;
    }

    @Override
    public String toString() {
        return "master{" +
                "food='" + food + '\'' +
                ", water=" + water +
                '}';
    }


    @Serial
    private void writeObject(ObjectOutputStream oos) throws IOException {
        oos.defaultWriteObject();
        String encPassword= Base64.getEncoder().encodeToString(food.getBytes());
        System.out.println("Food encryption: "+encPassword);
        oos.writeObject(encPassword);
    }

    @Serial
    private void readObject(ObjectInputStream ois) throws IOException, ClassNotFoundException {
        ois.defaultReadObject();

        String ePassword= (String) ois.readObject();
        food= new String(Base64.getDecoder().decode(ePassword));
        System.out.println("food: "+food);
    }
}

public class Java_86_Custom_Serialization {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        master mas= new master("Poli Bhaji",1);
        ObjectOutputStream oos= new ObjectOutputStream(new FileOutputStream("master.ser"));
        oos.writeObject(mas);
        System.out.println("Serialization Completed!!");

        ObjectInputStream ois= new ObjectInputStream(new FileInputStream("master.ser"));
        master mas2= (master) ois.readObject();
        System.out.println(mas2);



    }
}


/**

 ### What is Custom Serialization in Java?

 Custom serialization in Java allows you to take control over how an object's state is written to and read from a byte stream during the serialization and deserialization processes. While the default serialization (via implementing the `Serializable` interface) automatically handles converting an object's non-transient fields to a byte stream, custom serialization lets you override this behavior for more flexibility.


 This is achieved primarily by implementing two private methods in your class:
 - `private void writeObject(ObjectOutputStream out) throws IOException`
 - `private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException`


 These methods are invoked automatically by the Java serialization mechanism when you call `ObjectOutputStream.writeObject()` or `ObjectInputStream.readObject()`. If these methods are not present, Java falls back to the default serialization behavior.


 Custom serialization is part of the Java Object Serialization Specification and has been available since Java 1.1. It's useful when the default mechanism isn't sufficient, but note that Java serialization in general is considered legacy and can have security implications (e.g., deserialization vulnerabilities). For modern applications, alternatives like JSON (with libraries such as Jackson) or Protocol Buffers are often preferred.

 ### Why Use Custom Serialization?

 The default serialization works well for simple objects but has limitations:
 - **Sensitive Data Handling**: You might need to encrypt fields (e.g., passwords) before serializing or exclude them entirely without
 using `transient`.

 - **Non-Serializable Fields**: If an object contains fields that aren't serializable (e.g., threads, sockets, or third-party objects), you can manually handle their state.

 - **Derived or Computed Fields**: Fields that are calculated from others can be recomputed during deserialization instead of being
 stored.

 - **Versioning and Compatibility**: Handle changes in class structure across versions, like adding/removing fields, without breaking deserialization.

 - **Performance Optimization**: Reduce the size of the serialized form by compressing data or omitting redundant information.

 - **Custom Logic**: Perform validation, logging, or transformations during serialization/deserialization.

 Without custom serialization, you'd be limited to `transient` fields or switching to the `Externalizable` interface (which requires implementing `writeExternal` and `readExternal` for even more control but skips default behavior entirely).

 ### The Process of Custom Serialization

 The custom serialization process integrates seamlessly with the standard serialization flow:

 1. **Serialization Phase (Writing the Object)**:

 - When `ObjectOutputStream.writeObject(obj)` is called, the JVM checks if the class implements `Serializable`.
 - If `writeObject` is defined in the class, it's invoked instead of the default mechanism.
 - Inside `writeObject`, you typically:
 - Call `out.defaultWriteObject()` to serialize the non-transient fields using the default behavior.
 - Add custom logic before or after this call (e.g., encrypt a field, write additional data).
 - The method must throw `IOException` if something goes wrong.
 - The entire object graph is still serialized recursively, so referenced objects must be serializable unless handled customly.

 2. **Deserialization Phase (Reading the Object)**:

 - When `ObjectInputStream.readObject()` is called, the JVM reconstructs the object.
 - If `readObject` is defined, it's invoked after the object is allocated but before it's fully initialized.
 - Inside `readObject`, you typically:
 - Call `in.defaultReadObject()` to deserialize the non-transient fields using the default behavior.
 - Add custom logic (e.g., decrypt a field, reinitialize transient fields).
 - The method must throw `IOException` and `ClassNotFoundException`.
 - After `readObject`, the object is ready for use.

 3. **Optional: Handling No-Data Scenarios**:

 - Implement `private void readObjectNoData() throws ObjectStreamException` to handle cases where the serialized stream doesn't match the class (e.g., due to inheritance or versioning issues). This is rare but useful for robust versioning.

 4. **Version Control**:

 - Always define `private static final long serialVersionUID` to ensure compatibility. If the UID matches, deserialization proceeds even if the class has changed slightly.

 5. **Security Considerations**:

 - Custom serialization can introduce vulnerabilities if not careful (e.g., deserializing untrusted data). Use `ObjectInputFilter` (introduced in Java 9) to restrict deserialization.
 - Avoid serializing sensitive data; encrypt it if necessary.


 ### Advanced Features in Custom Serialization

 - **Specifying Serializable Fields Explicitly**:

 - Use `ObjectStreamField[] serialPersistentFields` to declare exactly which fields should be serialized, overriding the default.

 - Example:


 private static final ObjectStreamField[] serialPersistentFields = {
 new ObjectStreamField("name", String.class),
 new ObjectStreamField("age", int.class)
 };


 - In `writeObject`, use `PutField` to write values: `ObjectOutputStream.PutField fields = out.putFields(); fields.put("name", name); out.writeFields();`
 - In `readObject`, use `GetField`: `ObjectInputStream.GetField fields = in.readFields(); name = (String) fields.get("name", null);`

 - **Inheritance Considerations**:

 - If a superclass is serializable, its `writeObject`/`readObject` are called first (via `defaultWriteObject`/`defaultReadObject`).
 - For non-serializable superclasses, only the subclass fields are serialized.

 - **Proxy Classes**:
 - Advanced: Use `writeReplace` and `readResolve` to substitute objects during serialization (e.g., for singletons).

 ### Potential Pitfalls
 - **Forgetting Defaults**: Always call `defaultWriteObject`/`defaultReadObject` unless you want to handle everything manually.
 - **Order Matters**: Custom data must be written/read in the same order.
 - **Exceptions**: Unhandled exceptions can leave streams in inconsistent states.
 - **Performance**: Custom logic adds overhead; test for large objects.
 - **Security**: Deserialization gadgets can exploit custom methods; validate inputs.

 For even more control, consider `Externalizable`, but it requires implementing everything from scratch. If you're dealing with complex objects, test serialization round-trips thoroughly.
 ``` */