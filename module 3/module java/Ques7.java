public class Ques7 {
    public static void main(String[] args) {
        double myDouble = 9.78;
        int myInt = (int) myDouble;
        System.out.println("Double value: " + myDouble);
        System.out.println("Casted to int (explicit): " + myInt);
        
        int anotherInt = 15;
        double anotherDouble = anotherInt;
        System.out.println("Integer value: " + anotherInt);
        System.out.println("Casted to double (automatic): " + anotherDouble);
    }
}
