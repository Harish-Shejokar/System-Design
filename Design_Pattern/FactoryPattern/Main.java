

interface PaymentMethod {
    void pay(double amount);
}

class CreditCard implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Payment done by CreditCard");
    }
}

class UPI implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Payment done by UPI");
    }
}


class Paypal implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Payment done by Paypal");
    }
}

class PaymentFactory {
    public static PaymentMethod getPaymentMethod(String paymentType) {
        if (paymentType == "CreditCard") {
            return new CreditCard();
        } else if (paymentType == "UPI") {
            return new CreditCard();
        } else if (paymentType == "Paypal") {
            return new CreditCard();
        } else {
            throw new IllegalArgumentException("unknow paymentMethod type");
        }
    }
    
    private void pay(){

    }
}


class CheckoutService {
    public void checkout(String paymentType, double amount) {
        PaymentMethod payment = PaymentFactory.getPaymentMethod(paymentType);
        payment.pay(amount);
    }
}

public class Main {
    public static void main(String[] args) {
        CheckoutService checkout = new CheckoutService();
        
        checkout.checkout("upi", 499.0);        
        checkout.checkout("creditcard", 1200.0); 
    }
}