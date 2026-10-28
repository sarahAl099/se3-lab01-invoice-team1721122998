

public class WhatsAppSender implements InvoiceSender {

    private InvoiceFormatter formatter;

    public WhatsAppSender(InvoiceFormatter formatter) {
        this.formatter = formatter;
    }

    @Override
    public void send(Invoice invoice) {
        String invoiceText = formatter.formatInvoice(
                invoice.getNumber(),
                invoice.getItems(),
                invoice.calculateTotal()
        );
        System.out.println(invoiceText);
        System.out.println("Sending sendwhatsapp...");
    }
}
