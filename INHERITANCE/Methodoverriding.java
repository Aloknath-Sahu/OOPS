public class Methodoverriding {
    public static void main(String[] args) {
        Derived obj = new Derived();
        obj.display();
    }
}
class Base{
    void display(){
        System.out.println("Inside Base display");
    }
}
class Derived extends Base{
    @Override
    void display(){
        System.out.println("Inside Derived display");
    }
}
