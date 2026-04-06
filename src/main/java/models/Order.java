package models;

import java.util.List;

public class Order {

  private String customerName;
  private String customerPhone;
  private List<OrderItem> items;

  public Order() {}

  public String getCustomerName() { return customerName; }
  public void setCustomerName(String customerName) { this.customerName = customerName; }

  public String getCustomerPhone() { return customerPhone; }
  public void setCustomerPhone(String customerPhone) { this.customerPhone = customerPhone; }

  public List<OrderItem> getItems() { return items; }
  public void setItems(List<OrderItem> items) { this.items = items; }

  public static class OrderItem {
    private Long partId;
    private int quantity;

    public OrderItem() {}

    public Long getPartId() { return partId; }
    public void setPartId(Long partId) { this.partId = partId; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
  }
}