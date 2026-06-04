public class Ques12 {
    
    public static int add(int a, int b) {
        return a + b;
    }
    
    public static double add(double a, double b) {
        return a + b;
    }
    
    public static int add(int a, int b, int c) {
        return a + b + c;
    }
    
    public static void main(String[] args) {
        System.out.println("Adding 5 and 10 (int, int): " + add(5, 10));
        System.out.println("Adding 2.5 and 3.7 (double, double): " + add(2.5, 3.7));
        System.out.println("Adding 10, 20, and 30 (int, int, int): " + add(10, 20, 30));
    }
}
