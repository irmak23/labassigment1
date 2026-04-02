public class InvoiceBad {
    private double amount;

    public InvoiceBad(double amount) { this.amount = amount; }

    public void saveToDatabase() {
        System.out.println("Saving invoice to MySQL database...");
    }

    public void sendEmail() {
        System.out.println("Sending invoice email to customer...");
    }
}
