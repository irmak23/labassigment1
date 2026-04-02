package mixed.good_practice;

import java.io.FileWriter;
import java.io.IOException;

interface PaymentGateway {
    void pay(double amount);
}

class BankAPI implements PaymentGateway {
    @Override
    public void pay(double amount) {
        System.out.println("Transaction done.");
    }
}

class Logger {
    public void log(String message) {
        try (FileWriter writer = new FileWriter("log.txt", true)) {
            writer.write(message + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

public class PaymentProcessor {
    private PaymentGateway gateway;
    private Logger logger;

    public PaymentProcessor(PaymentGateway gateway, Logger logger) {
        this.gateway = gateway;
        this.logger = logger;
    }

    public void processPayment(double amount) {
        gateway.pay(amount);
        logger.log("Paid: " + amount);
    }
}