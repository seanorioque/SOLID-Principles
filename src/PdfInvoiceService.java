public class PdfInvoiceService implements InvoiceService {
  @Override
  public void generateInvoice(Order order, String fileName) {
    System.out.println("PDF invoice generated: " + fileName
        + " for " + order.getCustomerName());
  }
}
