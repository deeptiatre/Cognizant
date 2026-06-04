class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

public class Ques21 {
    public static void validateAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age is less than 18. Registration is invalid.");
        } else {
            System.out.println("Age is valid. Access granted.");
        }
    }
    
    public static void main(String[] args) {
        int ageInput = 16;
        System.out.println("Validating age: " + ageInput);
        try {
            validateAge(ageInput);
        } catch (InvalidAgeException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }
}
