package Java_Advanced;
class Car{
    private boolean is_tire_okay;
    private String name;

    public Car(boolean is_tire_okay, String name){
        this.is_tire_okay=is_tire_okay;
        this.name =name;
        System.out.println("This is "+name);
    }
    void test(){
        System.out.println("this is test func to see whether member inner class can access methods in outer class");
    }

    class engine{
            void start(){
                if(!is_tire_okay){
                    is_tire_okay=true;
                System.out.println("Aapla naana ekdam khankhanit vajtay");
                }
                else{
                    System.out.println("Interview ekdam top zalay");
                }
            }

            void stop(){
                if(is_tire_okay){
                    is_tire_okay=false;
                    System.out.println("Engine stopped working");
                }
                else{
                    System.out.println("It's already not working at all");
                }
            }
    }
}
public class Java46_Member_Inner_class {
    public static void main(String[] args) {
        Car car= new Car(false,"Jaguar");
        Car.engine eng= car.new engine();
        eng.start();
        eng.stop();
        eng.stop();

    }
}

/*
    1. A member inner class in Java is a type of nested class that is defined inside another class (the outer class) and is not declared as static.
       It is a non-static inner class, meaning it is associated with an instance of the outer class and can access all its members, including private
       fields and methods.

    2. What is a Member Inner Class?

      1. A member inner class is defined directly within the body of an outer class, at the same level as fields, methods, and constructors.
      2. It requires an instance of the outer class to exist because it is tied to an instance of the outer class.
      3. It can access all members (fields, methods, and constructors) of the outer class, including private ones, and vice versa (the outer class
         can access the inner class’s members).
      4. It is typically used when the inner class has a strong relationship with the outer class and needs to operate in the context of an outer class
         instance.

    3. Key Points to Remember

       A. A member inner class cannot have static members (fields, methods, or initializers) unless they are constants (i.e., static final).
       B. The inner class can be instantiated only through an instance of the outer class.
       C. If you need a class that is independent of the outer class instance, consider using a static nested class instead.
       D. Member inner classes are compiled into separate .class files, with the naming convention OuterClass$InnerClass.class.      */

