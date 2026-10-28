


import java.util.Locale;

public class Main {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);

        // Create dependencies
        InvoiceCalculator calculator = new InvoiceCalculator();
        InvoiceFormatter formatter = new InvoiceFormatter();

        InvoiceStorage databaseStorage = new DatabaseStorage();
        InvoiceStorage fileStorage = new FileStorage();

        InvoiceSender emailSender = new EmailSender(formatter);
        InvoiceSender whatsAppSender = new WhatsAppSender(formatter);

        // Create services
        InvoiceService databaseService = new InvoiceService(
                databaseStorage,
                emailSender,
                whatsAppSender
        );

        InvoiceService fileService = new InvoiceService(
                fileStorage,
                emailSender,
                whatsAppSender
        );

        // First invoice
        Invoice invoice1 = new Invoice(
                "INV-1",
                "lina@uni.edu",
                calculator,
                formatter
        );

        invoice1.addItem("Book", 100, 2);

        System.out.println("========== INVOICE 1 ==========");

        invoice1.printInvoice();

        databaseService.saveInvoice(invoice1, "DATABASE");
        System.out.println("DATABASE:");
        System.out.println(DatabaseStorage.getDatabase());

        fileService.saveInvoice(invoice1, "FILES");
        System.out.println("FILES:");
        System.out.println(FileStorage.getFiles());

        databaseService.sendEmail(invoice1);
        databaseService.sendWhatsApp(invoice1);

        System.out.printf(
                "Total: %.2f%n",
                invoice1.calculateTotal()
        );

        // Second invoice
        Invoice invoice2 = new Invoice(
                "INV-2",
                "omar@uni.edu",
                calculator,
                formatter
        );

        invoice2.addItem("Computer", 1200, 1);

        System.out.println();
        System.out.println("========== INVOICE 2 ==========");

        invoice2.printInvoice();

        fileService.saveInvoice(invoice2, "FILES");
        System.out.println("FILES:");
        System.out.println(FileStorage.getFiles());

        databaseService.saveInvoice(invoice2, "DATABASE");
        System.out.println("DATABASE:");
        System.out.println(DatabaseStorage.getDatabase());

        fileService.sendEmail(invoice2);
        fileService.sendWhatsApp(invoice2);

        System.out.printf(
                "Total: %.2f%n",
                invoice2.calculateTotal()
        );
    }
}
