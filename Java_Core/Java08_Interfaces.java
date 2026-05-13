package Java_Core;

abstract class vehicle_01{
    abstract void horn();
    abstract void headlight();
    int a=45;
}
interface vehicle_02{
    int b=45;
    void backlight();
    void engine();
}
interface  vehicle_03{
    int c= 45;
    void gearbox(int a, int m);
    void clutch(String a);
}
class audi extends vehicle_01 implements vehicle_02, vehicle_03{
    @Override
    void horn() {
        System.out.println("Horn check..1..2..3.. : Horn is running fine");
    }

    @Override
    void headlight() {
        System.out.println("Headlight check..1..2..3.. : Headlight is running fine");
    }

    @Override
    public void backlight() {
        System.out.println("Backlight check..1..2..3.. : Backlight is running fine");
    }

    @Override
    public void engine() {
        System.out.println("Engine check..1..2..3.. : Engine is running fine");
    }

    @Override
    public void gearbox(int a, int m) {
        System.out.println("Gearbox check..1..2..3.. : Gearbox is running fine, all thanks to id no. " + a+ " and id no. "+m);
    }

    @Override
    public void clutch(String a) {
        System.out.println("Clutch check..1..2..3.. : Clutch is running fine, all thanks to Mr. "+a);
    }
}
public class Java08_Interfaces {
    public static void main(String[]args){
        audi M3= new audi();
        M3.clutch("Hitman");
        M3.backlight();
        M3.horn();
        M3.gearbox(45,18);
        M3.headlight();
        M3.engine();
        System.out.println(M3.a=7);
        System.out.println(M3.b);
        System.out.println(M3.c);

    }
}


        /*  1. Java interfaces are different from abstract classes, they are group of related methods with empty bodies
            2. In abstract classes, methods can be non-abstract as long as any one method is abstract
            3. However, in interfaces, all the methods are abstract
            4. You can't make an object of interfaces, but you can make reference of it
            5. w.k.t multiple inheritance is not allowed in Java, but a class can implement multiple interfaces
            6. While inheriting interface, "implements" keyword is used
            7. The class that is inheriting interface should define all the methods in that interface
            8. Whenever you're implementing methods present in interface in the class, they must be declared PUBLIC
            9. Along with inheriting multiple interfaces, we can also inherit single abstract or normal class as well,
                first use "extends", then "implements" keyword
            10. You can define properties (int a=45;) in interfaces, however, that property cannot be modified later,
                however we can modify them in inherited class
            11. Remember, interfaces cannot implement another interfaces, but they can extend interfaces, while only classes can
                implement interfaces
            12. Interface methods are public by default */