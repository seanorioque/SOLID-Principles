public class OrderTest {
  public static void main(String[] args) {
    Order order = new Order("John Doe", "123 Main St", 10.0, 2);

    OrderProcessor processor = new OrderProcessor(
        new OrderCalculator(),
        new OrderService(),
        new EmailNotificationService(), // swap to SmsNotificationService anytime
        new PdfInvoiceService()
    );

    processor.process(order, "johndoe@example.com", "order_123.pdf");
  }
}