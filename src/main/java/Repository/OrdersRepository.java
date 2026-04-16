package Repository;

import models.Order;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

public class OrdersRepository {

  private static final OrdersRepository INSTANCE = new OrdersRepository();

  private final List<Order> orders = new CopyOnWriteArrayList<>();
  private final AtomicLong idCounter = new AtomicLong(1L);

  private OrdersRepository() {}

  public static OrdersRepository getInstance() {
    return INSTANCE;
  }

  public List<Order> findAll() {
    return new ArrayList<>(orders);
  }

  public Order save(Order order) {
    order.setOrderId(idCounter.getAndIncrement());
    orders.add(order);
    return order;
  }

  public boolean deleteById(Long id) {
    return orders.removeIf(o -> o.getOrderId().equals(id));
  }
}