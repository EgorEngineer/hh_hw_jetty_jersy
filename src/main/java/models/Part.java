package models;

public class Part {

  private Long id;
  private String name;
  private String brand;
  private String category;
  private double price;
  private int stock;

  public Part() {}

  public Part(Long id, String name, String brand, String category, double price, int stock) {
    this.id = id;
    this.name = name;
    this.brand = brand;
    this.category = category;
    this.price = price;
    this.stock = stock;
  }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public String getName() { return name; }
  public void setName(String name) { this.name = name; }

  public String getBrand() { return brand; }
  public void setBrand(String brand) { this.brand = brand; }

  public String getCategory() { return category; }
  public void setCategory(String category) { this.category = category; }

  public double getPrice() { return price; }
  public void setPrice(double price) { this.price = price; }

  public int getStock() { return stock; }
  public void setStock(int stock) { this.stock = stock; }
}