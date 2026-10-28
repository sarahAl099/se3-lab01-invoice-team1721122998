

public class InvoiceService {

    private InvoiceStorage storage;
    private InvoiceSender emailSender;
    private InvoiceSender whatsAppSender;

    public InvoiceService(
            InvoiceStorage storage,
            InvoiceSender emailSender,
            InvoiceSender whatsAppSender) {

        this.storage = storage;
        this.emailSender = emailSender;
        this.whatsAppSender = whatsAppSender;
    }

    public void saveInvoice(Invoice invoice, String type) {
        storage.save(invoice, type);
    }

    public void sendEmail(Invoice invoice) {
        emailSender.send(invoice);
    }

    public void sendWhatsApp(Invoice invoice) {
        whatsAppSender.send(invoice);
    }
}
