public class Multilevelinheritance {
    public static void main(String[] args) {
        Dog obj = new Dog();
        obj.bark();

    }
}

class Livingthing {
    void breathe() {
        System.out.println("Breathing");
    }
}

class Animal extends Livingthing {
    void eat() {  
        System.out.println("Eating");
    }
}

class Dog extends Animal {
    void bark() {  // If private written then we cant acsess from main function
        System.out.println("Barking");
    }
}
