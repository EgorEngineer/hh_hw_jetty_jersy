package Resources;

import models.Order;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@Path("/orders")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class OrdersResource {

  private static final List<Map<String, Object>> ORDERS = new CopyOnWriteArrayList<>();
  private static final AtomicLong ORDER_COUNTER = new AtomicLong(1L);

  @GET
  public Response getAllOrders() {
    return Response.ok(new ArrayList<>(ORDERS)).build();
  }

  @POST
  public Response createOrder(Order order) {
    if (order == null || order.getCustomerName() == null || order.getCustomerName().isBlank()) {
      return Response.status(Response.Status.BAD_REQUEST)
          .entity("{\"error\": \"Поле customerName обязательно\"}")
          .build();
    }
    if (order.getItems() == null || order.getItems().isEmpty()) {
      return Response.status(Response.Status.BAD_REQUEST)
          .entity("{\"error\": \"Заказ должен содержать хотя бы одну позицию\"}")
          .build();
    }

    long orderId = ORDER_COUNTER.getAndIncrement();
    Map<String, Object> savedOrder = Map.of(
        "orderId", orderId,
        "customerName", order.getCustomerName(),
        "customerPhone", order.getCustomerPhone() != null ? order.getCustomerPhone() : "",
        "items", order.getItems(),
        "status", "ПРИНЯТ"
    );
    ORDERS.add(savedOrder);

    return Response.status(Response.Status.CREATED).entity(savedOrder).build();
  }
}