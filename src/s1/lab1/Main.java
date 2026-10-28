
package s1.lab1;

import java.util.Locale;

public class Main {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);

        // First invoice
        Invoice invoice1 = new Invoice(1, "lina@uni.edu");
        invoice1.addItem("Book", 100, 2);

        System.out.println("========== INVOICE 1 ==========");

        invoice1.printInvoice();

        // Save to DATABASE
        invoice1.saveToDatabase("DATABASE");
        System.out.println("DATABASE:");
        System.out.println(Invoice.DATABASE);

        // Save to FILES
        invoice1.saveToDatabase("FILES");
        System.out.println("FILES:");
        System.out.println(Invoice.FILES);

        // Send email and WhatsApp
        invoice1.sendEmail();
        invoice1.sendwhatsapp();

        // Print total
        System.out.println(
                "Total: " + String.format(
                        Locale.US, "%.2f",
                        invoice1.calculateTotal()
                )
        );


        // Second invoice
        Invoice invoice2 = new Invoice(2, "omar@uni.edu");
        invoice2.addItem("Computer", 1200, 1);

        System.out.println();
        System.out.println("========== INVOICE 2 ==========");

        invoice2.printInvoice();

        // Save to FILES
        invoice2.saveToDatabase("FILES");
        System.out.println("FILES:");
        System.out.println(Invoice.FILES);

        // Save to DATABASE
        invoice2.saveToDatabase("DATABASE");
        System.out.println("DATABASE:");
        System.out.println(Invoice.DATABASE);

        // Send email and WhatsApp
        invoice2.sendEmail();
        invoice2.sendwhatsapp();

        // Print total
        System.out.println(
                "Total: " + String.format(
                        Locale.US, "%.2f",
                        invoice2.calculateTotal()
                )
        );
    }
}
