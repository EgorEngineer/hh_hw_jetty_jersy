package models;

public class OrderRequestDto {
  private String customerName;
  private Long partId;

  public OrderRequestDto() {}

  public String getCustomerName() { return customerName; }
  public void setCustomerName(String customerName) { this.customerName = customerName; }

  public Long getPartId() { return partId; }
  public void setPartId(Long partId) { this.partId = partId; }
}
