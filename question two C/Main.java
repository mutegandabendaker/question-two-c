

package paymentdemo.main;


public class Main {

    //  Define the interface
    interface PaymentMethod {
        void verify();
        double pay(double amount);
    }

    //  Implement BankPayment
    static class BankPayment implements PaymentMethod {
        @Override
        public void verify() {
            System.out.println("Bank confirmed");
        }
        @Override
        public double pay(double amount) {
            System.out.println("Bank paid: " + amount);
            return amount;
        }
    }

        //  Implement MobileMoneyPayment
    static class MobileMoneyPayment implements PaymentMethod {
        @Override
        public void verify() {
            System.out.println("Transaction ID verified");
        }
        @Override
        public double pay(double amount) {
            System.out.println("Mobile Money paid: " + amount);
            return amount;
        }
    }

    //  PaymentProcessor class
    static class PaymentProcessor {
        void process(double total, PaymentMethod[] methods, double[] percentages) {
            for (int i = 0; i < methods.length; i++) {
                double part = total * percentages[i];
                methods[i].verify();
                methods[i].pay(part);
            }
            System.out.println("Receipt: Paid " + total);
        }
    }
        //  Main method to run everything
    public static void main(String[] args) {
        PaymentMethod bank = new BankPayment();
        PaymentMethod mobile = new MobileMoneyPayment();

        PaymentMethod[] methods = { bank, mobile };
        double[] percentages = { 0.4, 0.6 }; // 40% Bank, 60% Mobile

        PaymentProcessor processor = new PaymentProcessor();
        processor.process(120000, methods, percentages);
    }
}





  
