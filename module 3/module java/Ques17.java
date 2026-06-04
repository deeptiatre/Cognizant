class Car {
    String make;
    String model;
    int year;
    
    Car(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }
    
    void displayDetails() {
        System.out.println("Car Details: " + year + " " + make + " " + model);
    }
}

public class Ques17 {
    public static void main(String[] args) {
        Car car1 = new Car("Honda", "Civic", 2021);
        Car car2 = new Car("Ford", "Mustang", 2023);
        
        car1.displayDetails();
        car2.displayDetails();
    }
}
