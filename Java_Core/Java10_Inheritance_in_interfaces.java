package Java_Core;

interface writer{
    void ink();
    void ink_body();
}
interface upgraded_writer extends writer{
    void pen();
    void pen_body();
}

class abc implements upgraded_writer{
    void hiP(){
        System.out.println("Hello");
    }
    public void ink(){
        System.out.println("this pen has ink");
    }
    public void ink_body(){
        System.out.println("this pen has ink body");
    }
    public void pen(){
        System.out.println("this Java_Core.writer gas pen");
    }
    public void pen_body(){
        System.out.println("this Java_Core.writer has pen body");
    }
}

public class Java10_Inheritance_in_interfaces {
    public static void main(String[]args){
      abc ab= new abc();
      ab.hiP();
      ab.ink();
      ab.ink_body();
      ab.pen();
      ab.pen_body();
    }
}

/* Inheritance in interfaces works just like inheritance in classes */
