class Animal {
    void makeSound() {
        System.out.println("Generic animal sound...");
    }
}

class Dog extends Animal {
    @Override
    void makeSound() {
        System.out.println("Bark");
    }
}

public class Ques18 {
    public static void main(String[] args) {
        Animal myAnimal = new Animal();
        Dog myDog = new Dog();
        
        System.out.print("Animal: ");
        myAnimal.makeSound();
        
        System.out.print("Dog: ");
        myDog.makeSound();
    }
}
