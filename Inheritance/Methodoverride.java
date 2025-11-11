package Inheritance;

// Parent class
class Payment {
    public void pay() {
        System.out.println("Payment processed.");
    }
}

// Child class overriding pay method
class CreditCardPayment extends Payment {
    @Override
    public void pay() {
        System.out.println("Payment processed via Credit Card.");
    }
}

// Child class overriding pay method
class PayPalPayment extends Payment {
    @Override
    public void pay() {
        System.out.println("Payment processed via PayPal.");
    }
}

public class Methodoverride {
    public static void main(String[] args) {
        // Payment object (parent)
        Payment payment = new Payment();
        payment.pay();  // Calls Payment class method

        // CreditCardPayment object
        Payment creditPayment = new CreditCardPayment();
        creditPayment.pay();  // Calls overridden method in CreditCardPayment class

        // PayPalPayment object
        Payment paypalPayment = new PayPalPayment();
        paypalPayment.pay();  // Calls overridden method in PayPalPayment class
    }
}

