public class Paymentdemo {
    public static void main(String[] args) {
        payment Payment; 
        Payment = new cardpayment(); //Object craetion payment is user defined data type and Payment is variable
        Payment.pay(150000);

    }
}

class payment {
    void pay(double amount) {
        System.out.println("Generic payment: " + amount);
    }
}

class cardpayment extends payment {
    @Override
    void pay(double amount) {
        System.out.println("Paid by card: " + amount);
    }
}

class upipayment extends payment {
    @Override
    void pay(double amount) {
        System.out.println("Paid by upi: " + amount);
    }
}
