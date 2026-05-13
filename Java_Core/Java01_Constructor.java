package Java_Core;

public class Java01_Constructor {
    public static class constructors {
        private int id;
        private String name;

        constructors() {
            System.out.println("Hello this is a defualt constructor");
        }
        constructors(int a,String b){
            this.id=a;
            this.name=b;
            System.out.println("my id is "+id);
            System.out.println("my name is "+name);
            }
        public void getname(String e){
            this.name=e;
            System.out.println("Entered name is "+e);
        }
    }
    public static void main(String[] args) {
        constructors constructor = new constructors();
        constructors constructor1= new constructors(45, "Hitman");
        constructor1.getname(constructor1.name);
    }

}