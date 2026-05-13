package Java_Advanced;
class creature{

}
class animal extends creature{
    public void call_me(){
        System.out.println("I am Animal");
    }
}

class dog extends animal{}
class cat extends animal{}
class husky extends dog{}
class kalu extends cat{}

class home <T extends animal >{
   private T animal1;
   private T animal2;

    public home(T animal1, T animal2) {
        this.animal1 = animal1;
        this.animal2= animal2;
        System.out.println("this is "+animal1+" and "+animal2);
    }

    public T getAnimal2() {
        animal1.call_me();
        return animal2;
    }
    /*11. Now, if we're not bounding home class with any other class like animal, in home's method for eg. getanimal1, we cannot
    call animal's method call_me, it is because, currently, home ain't bounding animal but it is bounding entire object class
   12. Once we bound home with animal, in home's methods, we can call animal's methods */

    public void setAnimal2(T animal2) {
        this.animal2 = animal2;
    }

    public T getAnimal1() {
        return animal1;
    }

    public void setAnimal1(T animal1) {
        this.animal1 = animal1;
    }
}

public class Java35_Upper_Bound {
    public static void main(String[] args) {
        home<dog> doghome= new home<>(new dog(), new husky());
        home<cat> cathome= new home<>(new cat(), new kalu());
       // home<Number> inte= new home<>( Integer.valueOf(10), Double.valueOf(1.24));

        dog bholu= new dog();
        husky husku= new husky();

        bholu.call_me();
        husku.call_me();

        System.out.println(doghome.getAnimal1());
        System.out.println(doghome.getAnimal2());


        doghome.getAnimal1().call_me();
    }

}


/* 1. If you observed the hierarchy here, as we're creating a dog type reference, we can set object of dog class or husky class as well
  2. It is because husky class is extending dog class, but we cannot set object of any other class, even the superclass of animal
  3. It is because upper bound for object doghome is set as dog, so only dog and husky is accessible

  4. Now, if you see, call_me method is directly accesible to bholu and husku object, but it is not accessible to doghome object
  5. it is because doghome is object of home reference and home is not extending animal class on the contrary, husky and dog
    are extending animal class so it is only logical that both have access to call_me
  6. So, even though we'vce provided generic type as dog to th generic class home for doghome object, it won't have animal
     classes's methods accessible

  7. If you still want to use call_me on doghome, you can use it through method getAnimal as doghome.getAnimal1().call_me();
  8. this getAnimal1 is returning animal 1 object, which is set as new dog() for this doghouse object, and as dog extends animal,
     we're now getting access to call_me

  9. Now if you see, Home doesn't have bound yet, so we can use any object like dog, cat, animal, husky, kalu, Integer, String etc.
  10. If we set bound as animal, it will restrict the objects to use reference and object of animal class or its subclass

       */