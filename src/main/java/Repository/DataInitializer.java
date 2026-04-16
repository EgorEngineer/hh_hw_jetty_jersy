package Repository;

import models.Part;
import models.Order;

public class DataInitializer {
  public static void initParts() {
    PartsRepository repo = PartsRepository.getInstance();

    Part part1 = new Part();
    part1.setName("Масляный фильтр");
    part1.setBrand("Bosch");
    part1.setCategory("Фильтры");
    part1.setPrice(650.00);
    part1.setStock(120);

    Part part2 = new Part();
    part2.setName("Тормозные колодки передние");
    part2.setBrand("TRW");
    part2.setCategory("Тормоза");
    part2.setPrice(2400.00);
    part2.setStock(45);

    Part part3 = new Part();
    part3.setName("Свечи зажигания (комплект)");
    part3.setBrand("NGK");
    part3.setCategory("Зажигание");
    part3.setPrice(1800.00);
    part3.setStock(80);

    Part part4 = new Part();
    part4.setName("Воздушный фильтр");
    part4.setBrand("Mann");
    part4.setCategory("Фильтры");
    part4.setPrice(900.00);
    part4.setStock(95);

    Part part5 = new Part();
    part5.setName("Ремень ГРМ");
    part5.setBrand("Gates");
    part5.setCategory("Двигатель");
    part5.setPrice(3200.00);
    part5.setStock(30);

    repo.save(part1);
    repo.save(part2);
    repo.save(part3);
    repo.save(part4);
    repo.save(part5);
  }

  public static void initOrders() {
    OrdersRepository repo = OrdersRepository.getInstance();

    Order order1 = new Order();
    order1.setCustomerName("Иван Петров");
    order1.setPartId(1L);

    Order order2 = new Order();
    order2.setCustomerName("Сергей Иванов");
    order2.setPartId(3L);

    repo.save(order1);
    repo.save(order2);
  }
}
