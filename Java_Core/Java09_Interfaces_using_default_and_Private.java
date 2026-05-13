package Java_Core;

interface aot{
    void titan();
    void swords();
    void guild();
    private void villain(){
        System.out.println("Villain is Eren");
    }
    default void heroes(){
        villain();
        System.out.println("Heroes are Eren, Armin, Levi and Mikasa");
    }
}
interface aot_02{
    void uniform();
    void shinzo_sasageyo();
}
class aot_03 implements aot,aot_02{
    @Override
    public void shinzo_sasageyo() {
        System.out.println("shinzo_sasageyo");
    }

    @Override
    public void guild() {
        System.out.println("There are 3 guilds here");
    }

    @Override
    public void uniform() {
        System.out.println("Each guild have different uniform");
    }

    @Override
    public void swords() {
        System.out.println("Swords are sharp af");
    }

    @Override
    public void titan() {
        System.out.println("Titans are big af");
    }
}
public class Java09_Interfaces_using_default_and_Private {
    public static void main(String[]args){
        aot_03 aot1= new aot_03();
        aot1.guild();
        aot1.swords();
        aot1.shinzo_sasageyo();
        aot1.titan();
        aot1.uniform();
        aot1.heroes();
    }
}

/* 1. Default method is used to define any method in interface that was mistakenly not declared while classes inheriting interface
   2. Generally, this sudden declared method will require us to make change and define that method in each inherited class,
      to avoid that default is used
   3. because, with default, we do not need to declare newly added method specifically in each inherited class
   4. Declaring default method in interface itself will let all the inherited class use that method
   5. Here due to private access modifier of "villain" method, we were unable to call it directly using object,
      hence, we called it using another method
 */
