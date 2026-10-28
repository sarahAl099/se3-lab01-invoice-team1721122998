


import java.util.ArrayList;
import java.util.List;

public class Invoice {

    private String number;
    private String customerEmail;
    private List<InvoiceItem> items;

    private InvoiceCalculator calculator;
    private InvoiceFormatter formatter;

    public Invoice(
            String number,
            String customerEmail,
            InvoiceCalculator calculator,
            InvoiceFormatter formatter) {

        this.number = number;
        this.customerEmail = customerEmail;
        this.calculator = calculator;
        this.formatter = formatter;
        this.items = new ArrayList<>();
    }

    public String getNumber() {
        return number;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public List<InvoiceItem> getItems() {
        return items;
    }

    public void addItem(String name, double price, int qty) {
        items.add(new InvoiceItem(name, price, qty));
    }

    public double calculateTotal() {
        return calculator.calculateTotal(items);
    }

    public String printInvoice() {
        String invoiceText = formatter.formatInvoice(
                number,
                items,
                calculateTotal()
        );

        System.out.println(invoiceText);
        return invoiceText;
    }
}
