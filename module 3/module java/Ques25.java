import java.util.HashMap;
import java.util.Scanner;

public class Ques25 {
    public static void main(String[] args) {
        HashMap<Integer, String> studentRecords = new HashMap<>();
        Scanner scanner = new Scanner(System.in);
        
        studentRecords.put(1, "Alice");
        studentRecords.put(2, "Bob");
        studentRecords.put(3, "Charlie");
        
        System.out.println("Current HashMap entries: " + studentRecords);
        
        System.out.print("Enter ID of student to find: ");
        int id = scanner.nextInt();
        
        if (studentRecords.containsKey(id)) {
            System.out.println("Student found: " + studentRecords.get(id));
        } else {
            System.out.println("Student ID not found.");
        }
        
        scanner.close();
    }
}
