package Java_Access_modifiers;

public class Java12_Access_modifiers {
    public static class checking_access {
        public int a = 45;
        int b = 7;
        protected int c = 18;
        private int d = 10;

        void printit() {

            System.out.println(a + "I'm public");
            System.out.println(b+ "I'm default");
            System.out.println(c+ "I'm protected");
            System.out.println(d+ "I'm private");

        }
    }
    static class checking_access2 extends checking_access{

        void printit2() {
            System.out.println(a=49);
            System.out.println(b=47);
            System.out.println(c=46);
            // System.out.println(d=45);  private variable, cannot be accessed
        }
    }
    public static void main(String[] args) {
        checking_access chk= new checking_access();
        chk.printit();
        checking_access2 chk2= new checking_access2();
        chk2.printit2();
    }
}
