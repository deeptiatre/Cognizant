public class Ques34 {
    public static void main(String[] args) {
        System.out.println("Module utils declaration: module com.utils { exports com.utils; }");
        System.out.println("Module greetings declaration: module com.greetings { requires com.utils; }");
        System.out.println("MathUtils class: public class MathUtils { public static int add(int a, int b) { return a + b; } }");
        System.out.println("Greetings Main class: public class Main { public static void main(String[] args) { System.out.println(com.utils.MathUtils.add(5, 10)); } }");
    }
}
