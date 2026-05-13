package Java_Advanced;

class student1 implements Cloneable{
    private int id;
    private String name;
    public student1(int id, String name){
        this.id=id;
        this.name=name;

    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "student1 {" +
                "id= " + id +
                ", name= '" + name + '\'' +
                '}';
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
         return super.clone(); // for shallow copy
//        return new student1(this.id,new String(this.name)); // for deep copy

    }
}
public class Java_87_Cloneable_Interface {
    public static void main(String[] args) throws CloneNotSupportedException {
        student1 stu= new student1(1,"Prasad");
        student1 stu2= (student1) stu.clone();
        System.out.println(stu);
        System.out.println(stu2);


    }
}

/**

 The **Cloneable interface** in Java is a marker interface defined in the `java.lang` package. It does not declare any methods but serves as a contract to indicate that a class supports cloning, allowing objects of that class to be copied using the `clone()` method defined in the `Object` class. Below is a detailed explanation of the `Cloneable` interface, its mechanics, uses, implementation details, and best practices.

 ---

 ### What is the Cloneable Interface?

 - **Definition**: The `Cloneable` interface is a marker interface, meaning it has no methods or fields. It signals to the Java runtime that the class implementing it allows its objects to be cloned using the `Object.clone()` method.
 - **Purpose**: It enables the creation of a copy (clone) of an object, either a **shallow copy** or a **deep copy**, depending on the implementation.
 - **Location**: Found in the `java.lang` package, so no import is required to use it.
 - **Default Behavior**: Without implementing `Cloneable`, calling `clone()` on an object throws a `CloneNotSupportedException`.

 ---

 ### How Cloning Works in Java

 The `Cloneable` interface works in conjunction with the `clone()` method of the `Object` class:

 - **Object.clone()**: The `Object` class provides a protected method `clone()` that performs a shallow copy of an object. A shallow copy copies the object's fields, but for reference types, it copies references, not the referenced objects.
 - **Role of Cloneable**: A class must implement the `Cloneable` interface to indicate that cloning is permitted. Without it, `clone()` throws `CloneNotSupportedException`.
 - **Shallow vs. Deep Copy**:
 - **Shallow Copy**: Copies the object's fields. If fields are primitive types, their values are copied. If fields are references, only the references are copied, not the objects they point to.
 - **Deep Copy**: Creates a new copy of the object and all objects referenced by its fields, recursively.

 ---

 ### Implementing the Cloneable Interface

 To make a class cloneable, you need to:
 1. Implement the `Cloneable` interface.
 2. Override the `clone()` method from the `Object` class to make it public and customize its behavior if needed.
 3. Handle shallow or deep copying based on the class's requirements.

 #### Example: Shallow Copy with Cloneable

 ```java
 public class Employee implements Cloneable {
 private String name;
 private int age;

 // Constructor
 public Employee(String name, int age) {
 this.name = name;
 this.age = age;
 }

 // Getters and setters
 public String getName() { return name; }
 public void setName(String name) { this.name = name; }
 public int getAge() { return age; }
 public void setAge(int age) { this.age = age; }

 // Override clone() method
 @Override
 public Object clone() throws CloneNotSupportedException {
 return super.clone(); // Calls Object's clone() for shallow copy
 }

 public static void main(String[] args) {
 try {
 Employee emp1 = new Employee("John", 30);
 Employee emp2 = (Employee) emp1.clone();

 System.out.println("Original: " + emp1.getName() + ", " + emp1.getAge());
 System.out.println("Clone: " + emp2.getName() + ", " + emp2.getAge());

 // Modify clone
 emp2.setName("Jane");
 System.out.println("After modification:");
 System.out.println("Original: " + emp1.getName() + ", " + emp1.getAge());
 System.out.println("Clone: " + emp2.getName() + ", " + emp2.getAge());
 } catch (CloneNotSupportedException e) {
 e.printStackTrace();
 }
 }
 }
 ```

  **Output**:
 ```
 Original: John, 30
 Clone: John, 30
 After modification:
 Original: John, 30
 Clone: Jane, 30
 ```

 - **Explanation**: In this example, `Employee` implements `Cloneable` and overrides `clone()` to perform a shallow copy. The cloned object (`emp2`) is a separate instance, so modifying its `name` does not affect `emp1`.

 #### Example: Deep Copy with Cloneable

 For objects with reference fields, a shallow copy may not suffice, as changes to the referenced objects affect both the original and the clone. A deep copy is needed to copy referenced objects.

 ```java
 import java.util.ArrayList;

 public class Department implements Cloneable {
 private String deptName;
 private ArrayList<String> employees;

 // Constructor
 public Department(String deptName, ArrayList<String> employees) {
 this.deptName = deptName;
 this.employees = employees;
 }

 // Getters and setters
 public String getDeptName() { return deptName; }
 public void setDeptName(String deptName) { this.deptName = deptName; }
 public ArrayList<String> getEmployees() { return employees; }
 public void setEmployees(ArrayList<String> employees) { this.employees = employees; }

 // Override clone() for deep copy
 @Override
 public Object clone() throws CloneNotSupportedException {
 // Perform shallow copy
 Department cloned = (Department) super.clone();
 // Perform deep copy for the employees list
 cloned.employees = new ArrayList<>(this.employees);
 return cloned;
 }

 public static void main(String[] args) {
 try {
 ArrayList<String> empList = new ArrayList<>();
 empList.add("John");
 empList.add("Jane");

 Department dept1 = new Department("Engineering", empList);
 Department dept2 = (Department) dept1.clone();

 System.out.println("Original: " + dept1.getDeptName() + ", " + dept1.getEmployees());
 System.out.println("Clone: " + dept2.getDeptName() + ", " + dept2.getEmployees());

 // Modify clone's employee list
 dept2.getEmployees().add("Bob");
 System.out.println("After modification:");
 System.out.println("Original: " + dept1.getDeptName() + ", " + dept1.getEmployees());
 System.out.println("Clone: " + dept2.getDeptName() + ", " + dept2.getEmployees());
 } catch (CloneNotSupportedException e) {
 e.printStackTrace();
 }
 }
 }
 ```

  **Output**:
 ```
 Original: Engineering, [John, Jane]
 Clone: Engineering, [John, Jane]
 After modification:
 Original: Engineering, [John, Jane]
 Clone: Engineering, [John, Jane, Bob]
 ```

 - **Explanation**: The `clone()` method creates a deep copy of the `employees` list by creating a new `ArrayList`. Changes to the cloned object's `employees` list do not affect the original.

 ---

 ### Uses of the Cloneable Interface

 1. **Creating Object Copies**:
 - Cloning is useful when you need a copy of an object to modify without affecting the original, such as in prototyping, testing, or undo functionality.

 2. **Immutable Object Patterns**:
 - In scenarios where immutability is desired, cloning allows you to create a new instance with modified values while keeping the original unchanged.

 3. **Object Duplication in Collections**:
 - When working with collections of objects (e.g., lists, maps), cloning can be used to create independent copies of objects to avoid unintended side effects.

 4. **Backup and Restore**:
 - Cloning is used in applications requiring a snapshot of an object's state for backup or rollback purposes.

 5. **Thread Safety**:
 - Cloning can help create thread-local copies of objects to avoid concurrent modification issues in multi-threaded environments.

 6. **Prototype Design Pattern**:
 - The `Cloneable` interface is commonly used in the Prototype design pattern, where objects are cloned to create new instances with similar properties.

 ---

 ### Key Considerations and Best Practices

 1. **Implementing Cloneable**:
 - Always implement `Cloneable` to avoid `CloneNotSupportedException`.
 - Override `clone()` to make it `public` and handle any custom cloning logic.

 2. **Shallow vs. Deep Copy**:
 - Use shallow copy for simple objects with primitive or immutable fields.
 - Implement deep copy for objects with mutable reference fields (e.g., collections, custom objects) to ensure independence.

 3. **Exception Handling**:
 - Handle `CloneNotSupportedException` when calling `clone()`, even though it’s rarely thrown if `Cloneable` is implemented.

 4. **Performance**:
 - Cloning can be faster than creating a new object from scratch, especially for complex objects, but deep copying can be resource-intensive.
 - Consider alternatives like copy constructors or factory methods for complex objects.

 5. **Thread Safety**:
 - The `clone()` method is not inherently thread-safe. Synchronize access ??? if necessary.

 6. **Security Concerns**:
 - Ensure that sensitive data in objects is handled carefully during cloning to avoid exposing it in unintended ways.

 7. **Alternatives to Cloneable**:
 - **Copy Constructors**: A constructor that takes an instance of the same class and copies its fields.
 ```java:disable-run
 public Employee(Employee other) {
 this.name = other.name;
 this.age = other.age;
 }
 ```
 - **Serialization**: Serialize and deserialize an object to create a deep copy (slower but reliable for complex objects).
 - **Builder Pattern or Factory Methods**: Explicitly create new instances with copied values.

 8. **Limitations of Cloneable**:
 - The `Cloneable` interface is considered flawed in Java's design because it lacks a public `clone()` method and clear contract for deep vs. shallow copying.
 - Many developers prefer copy constructors or other mechanisms for better control and clarity.

 9. **Java Version Notes**:
 - The `Cloneable` interface and `Object.clone()` have been part of Java since JDK 1.0 but are less commonly used in modern Java due to their limitations.
 - Libraries like Apache Commons Lang or Guava provide utilities for easier deep copying.

 ---

 ### Common Pitfalls

 1. **Forgetting to Implement Cloneable**:
 - Results in `CloneNotSupportedException` when `clone()` is called.

 2. **Shallow Copy Issues**:
 - Modifying mutable fields (e.g., collections) in the clone affects the original object.

 3. **Incomplete Deep Copy**:
 - Failing to copy nested objects properly can lead to unintended shared references.

 4. **Non-Cloneable Fields**:
 - If a field’s class does not implement `Cloneable`, calling `clone()` on it will throw an exception.

 ---

 ### Summary

 The `Cloneable` interface in Java is a marker interface that enables object cloning via the `Object.clone()` method. It is used to create shallow or deep copies of objects, supporting use cases like object duplication, immutability, and the Prototype design pattern. Implementing `Cloneable` requires overriding `clone()` and carefully handling shallow vs. deep copying based on the object’s structure. While useful, `Cloneable` has limitations, and alternatives like copy constructors or serialization may be preferred in modern Java applications for better clarity and control. Always consider the need for deep copying and thread safety when using cloning to avoid unintended side effects.
 ``` */  //Clonable Inteface Theory