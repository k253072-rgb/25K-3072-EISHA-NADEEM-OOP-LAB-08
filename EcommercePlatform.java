package LabTask08;

interface Payment{
    void processPayment();
}

class CreditCard implements Payment{
    public void processPayment(){
        System.out.println("Payment processed via Credit Card");
    }
}
class Paypal implements Payment{
    public void processPayment(){
        System.out.println("Payment processed via PayPal");
    }
}
class BankTransfer implements Payment{
    public void processPayment(){
        System.out.println("Payment processed via Bank Transfer");
    }
}
public class EcommercePlatform {
    public static void main(String[] args) {
        Payment p1 = new CreditCard();
        p1.processPayment();
        Payment p2 = new Paypal();
        p2.processPayment();
        Payment p3 = new BankTransfer();
        p3.processPayment();
    }
}
