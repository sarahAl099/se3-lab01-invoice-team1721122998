


import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class DatabaseStorage implements InvoiceStorage {

    private static final List<String> DATABASE = new ArrayList<>();

    @Override
    public void save(Invoice invoice, String type) {

        String record = String.format(
                Locale.US,
                "%s;%s;%.2f",
           invoice.getNumber().replace("INV-", ""),
                invoice.getCustomerEmail(),
                invoice.calculateTotal()
        );

        DATABASE.add(record);
    }

    public static List<String> getDatabase() {
        return DATABASE;
    }
}
