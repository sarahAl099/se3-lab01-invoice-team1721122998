
import java.util.List;
import java.util.Locale;

public class InvoiceFormatter {

    public String formatInvoice(
            String number,
            List<InvoiceItem> items,
            double total) {

        StringBuilder result = new StringBuilder();

        result.append("INVOICE ")
              .append(number)
              .append(System.lineSeparator());

        for (InvoiceItem item : items) {
            result.append(item.getName())
                  .append(" x")
                  .append(item.getQty())
                  .append(" = ")
                  .append(String.format(
                          Locale.US,
                          "%.2f",
                          item.getSubtotal()))
                  .append(System.lineSeparator());
        }

        result.append("TOTAL: ")
              .append(String.format(Locale.US, "%.2f", total));

        return result.toString();
    }
}
