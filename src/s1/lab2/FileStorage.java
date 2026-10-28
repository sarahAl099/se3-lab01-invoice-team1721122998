


import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class FileStorage implements InvoiceStorage {

    private static final List<String> FILES = new ArrayList<>();

    @Override
    public void save(Invoice invoice, String type) {

        String record = String.format(
                Locale.US,
                "%s;%s;%.2f",
          invoice.getNumber().replace("INV-", ""),
                invoice.getCustomerEmail(),
                invoice.calculateTotal()
        );

        FILES.add(record);
    }

    public static List<String> getFiles() {
        return FILES;
    }
}
