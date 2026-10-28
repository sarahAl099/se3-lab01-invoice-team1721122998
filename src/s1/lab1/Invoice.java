
package s1.lab1;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Invoice {

    private int number;
    private String customerEmail;
    private List<InvoiceItem> items;

    public static List<String> DATABASE = new ArrayList<>();
    public static List<String> FILES = new ArrayList<>();

    public Invoice(int number, String customerEmail) {
        this.number = number;
        this.customerEmail = customerEmail;
        this.items = new ArrayList<>();
    }

    public void addItem(String name, double price, int qty) {
        InvoiceItem item = new InvoiceItem(name, price, qty);
        items.add(item);
    }

    public List<InvoiceItem> getItems() {
        return items;
    }

    public double calculateTotal() {
        double subtotal = 0;

        for (InvoiceItem item : items) {
            subtotal += item.getPrice() * item.getQty();
        }

        if (subtotal > 1000) {
            subtotal = subtotal * 0.95;
        }

        double total = subtotal * 1.15;

        return total;
    }

    public String printInvoice() {
        StringBuilder result = new StringBuilder();

        result.append("INVOICE INV-")
              .append(number)
              .append("\n");

        for (InvoiceItem item : items) {
            double itemTotal = item.getPrice() * item.getQty();

            result.append(item.getName())
                  .append(" x")
                  .append(item.getQty())
                  .append(" = ")
                  .append(String.format(Locale.US, "%.2f", itemTotal))
                  .append("\n");
        }

        result.append("TOTAL: ")
              .append(String.format(Locale.US, "%.2f", calculateTotal()));

        String invoiceText = result.toString();

        System.out.println(invoiceText);

        return invoiceText;
    }

    public void saveToDatabase(String type) {
        String line = number + ";"
                + customerEmail + ";"
                + String.format(Locale.US, "%.2f", calculateTotal());

        if ("DATABASE".equals(type)) {
            DATABASE.add(line);
        } else {
            FILES.add(line);
        }
    }

    public String sendEmail() {
        String invoiceText = printInvoice();

        String message = "To: " + customerEmail
                + "\nSubject: Invoice INV-" + number
                + "\n\n" + invoiceText;

        System.out.println("Sending email...");

        return message;
    }

    public String sendwhatsapp() {
        String invoiceText = printInvoice();

        String message = "To: sendwhatsapp"
                + "\nSubject: Invoice INV-" + number
                + "\n\n" + invoiceText;

        System.out.println("Sending sendwhatsapp...");

        return message;
    }
}
