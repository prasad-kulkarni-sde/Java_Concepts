package Java_Advanced;

public class Java42_Enum_And_Generics {
    public enum Gen_enum{
        ADD, SUBTRACT, MULTIPLY, DIVIDE;

        public  <T extends Number> double apply(T a, T b){
            double m= switch (this){
                case ADD -> a.doubleValue()+ b.doubleValue();
                case MULTIPLY -> a.doubleValue()*b.doubleValue();
                case DIVIDE -> a.doubleValue()/b.doubleValue();
                case SUBTRACT -> a.doubleValue()-b.doubleValue();
            };
            return m;
        }
    }

    public static void main(String[] args) {
        System.out.println(Gen_enum.ADD.apply(5,9.3));
        System.out.println(Gen_enum.MULTIPLY.apply(5,36.9f));
        System.out.println(Gen_enum.SUBTRACT.apply(2.5,9));
        System.out.println(Gen_enum.DIVIDE.apply(100,0));
    }
}

/*
 */