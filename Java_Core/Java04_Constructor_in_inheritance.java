package Java_Core;

public class Java04_Constructor_in_inheritance {
    public static class base{
        public base(){
            System.out.println("this is a default constructor");
        }
        public base(int x){
            System.out.println("my age as a parameterizec constructor of Java_Core.base is "+x);
        }
    }
    public static class derived extends base{
        public derived(){
            System.out.println("this is default constructor of Java_Core.derived class");
        }
        public derived(int x, int y){
            super(x);
            System.out.println("my age as a parameterized constructor of derecived is "+y);
        }
    }
    public static class child extends derived{
        public child(){
            System.out.println("this is default constructor of child class");
        }
        public child(int x, int y, int z){
            super(x,y);
            System.out.println("my age as a parameterized constructor of Java_Core.base is "+z);
        }
    }
    public static void main(String[]args){
        child c= new child();
        child ch= new child(1,2,3);
    }
}
