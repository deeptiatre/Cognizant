import java.util.ArrayList;
import java.util.Scanner;

public class Ques24 {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter student names (type 'exit' to finish):");
        while (true) {
            System.out.print("Enter name: ");
            String name = scanner.nextLine();
            if (name.equalsIgnoreCase("exit")) {
                break;
            }
            students.add(name);
        }
        
        System.out.println("\nList of all student names:");
        for (String student : students) {
            System.out.println("- " + student);
        }
        
        scanner.close();
    }
}
