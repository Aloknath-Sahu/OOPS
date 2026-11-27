public class Methodoverloading {
    public static void main(String[] args) {
        Overloadmethod obj = new Overloadmethod();
        obj.addition(15, 20);
    }
}

class Overloadmethod {
    int addition(int a, int b) {
        return a + b;
    }

    int addition(int a, int b, int c) {
        return a + b + c;
    }

    double addition(int a, int b, int c, int d) {
        return a + b + c;
    }

    double addition(float a, float b, float c, float d) {
        return a + b + c;
    }

}
