


import java.util.List;

public class InvoiceCalculator {

    public double calculateTotal(List<InvoiceItem> items) {

        double subtotal = 0.0;

        for (InvoiceItem item : items) {
            subtotal += item.getSubtotal();
        }

        // Apply 5% discount when subtotal is greater than 1000
        if (subtotal > 1000) {
            subtotal = subtotal * 0.95;
        }

        // Add 15% tax
        double total = subtotal * 1.15;

        return total;
    }
}
