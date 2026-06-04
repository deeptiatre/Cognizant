import java.util.Scanner;

public class Ques14 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the number of elements: ");
        int n = scanner.nextInt();
        
        double[] arr = new double[n];
        double sum = 0;
        
        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextDouble();
            sum += arr[i];
        }
        
        double average = (n == 0) ? 0 : (sum / n);
        
        System.out.println("Sum of elements: " + sum);
        System.out.println("Average of elements: " + average);
        
        scanner.close();
    }
}
