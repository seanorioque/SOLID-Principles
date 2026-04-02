// High-level coordinator depends on interfaces, not concrete classes
public class OrderProcessor {
  private final OrderCalculator calculator;
  private final OrderService orderService;
  private final NotificationService notificationService;
  private final InvoiceService invoiceService;

  // Dependencies injected — swap implementations without touching this class
  public OrderProcessor(
      OrderCalculator calculator,
      OrderService orderService,
      NotificationService notificationService,
      InvoiceService invoiceService) {
    this.calculator = calculator;
    this.orderService = orderService;
    this.notificationService = notificationService;
    this.invoiceService = invoiceService;
  }

  public void process(Order order, String email, String invoiceFileName) {
    double total = calculator.calculateTotal(order);
    System.out.println("Order total: $" + total);

    orderService.placeOrder(order);
    invoiceService.generateInvoice(order, invoiceFileName);
    notificationService.sendNotification(email, "Your order total is $" + total);
  }
}