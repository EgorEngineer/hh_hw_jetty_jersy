package models;

public class Order {
  private Long orderId;
  private String customerName;
  private Long partId;

  public Order() {}

  public Long getOrderId() { return orderId; }
  public void setOrderId(Long orderId) { this.orderId = orderId; }

  public String getCustomerName() { return customerName; }
  public void setCustomerName(String customerName) { this.customerName = customerName; }

  public Long getPartId() { return partId; }
  public void setPartId(Long partId) { this.partId = partId; }
}