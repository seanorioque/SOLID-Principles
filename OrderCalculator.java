public class OrderCalculator {
  public double calculateTotal(Order order) {
    return order.getPrice() * order.getQuantity();
  }
}