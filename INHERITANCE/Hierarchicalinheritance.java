public class Hierarchicalinheritance {
    public static void main(String[] args) {

    }
}

class Shape {
    void describe() {
        System.out.println("I am Shape");
    }
}

class circle extends Shape {
    void drawcircle() {
        System.out.println("Drawing circle");
    }
}

class Rectangle extends Shape {
    void drawrectangle() {
        System.out.println("Drawing rectangle");
    }
}
