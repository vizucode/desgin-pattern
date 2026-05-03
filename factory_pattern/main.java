interface Payment {
    void pay(int amount);
}

class CreditCardPayment implements Payment {
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using Credit Card");
    }
}

class EWalletPayment implements Payment {
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using E-Wallet");
    }
}

class PaymentFactory {
    public static Payment getPayment(String type) {
        if (type.equalsIgnoreCase("credit")) {
            return new CreditCardPayment();
        } else if (type.equalsIgnoreCase("ewallet")) {
            return new EWalletPayment();
        }
        throw new IllegalArgumentException("Invalid payment type");
    }
}

public class Main {
    public static void main(String[] args) {
        Payment payment = PaymentFactory.getPayment("credit");
        payment.pay(500000);
    }
}
