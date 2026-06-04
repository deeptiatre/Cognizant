public class Ques8 {
    public static void main(String[] args) {
        int result1 = 10 + 5 * 2;
        int result2 = (10 + 5) * 2;
        
        System.out.println("Expression: 10 + 5 * 2 = " + result1);
        System.out.println("Explanation: In Java, multiplication (*) has higher precedence than addition (+), so 5 * 2 is evaluated first (10), and then added to 10.");
        
        System.out.println("Expression: (10 + 5) * 2 = " + result2);
        System.out.println("Explanation: Parentheses () have the highest precedence, so (10 + 5) is evaluated first (15), and then multiplied by 2.");
    }
}
