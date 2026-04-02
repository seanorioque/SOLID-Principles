// Responsible only for order data
public class Order {
  private final String customerName;
  private final String address;
  private final double price;
  private final int quantity;

  public Order(String customerName, String address, double price, int quantity) {
    this.customerName = customerName;
    this.address = address;
    this.price = price;
    this.quantity = quantity;
  }

  public String getCustomerName() { return customerName; }
  public String getAddress()      { return address; }
  public double getPrice()        { return price; }
  public int getQuantity()        { return quantity; }
}