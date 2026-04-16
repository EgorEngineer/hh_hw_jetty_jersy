package Resources;

import Repository.OrdersRepository;
import models.Order;
import models.OrderRequestDto;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import Repository.PartsRepository;

@Path("/orders")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class OrdersResource {

  private final OrdersRepository repository = OrdersRepository.getInstance();

  @GET
  public Response getAllOrders() {
    return Response.ok(repository.findAll()).build();
  }

  @POST
  public Response createOrder(OrderRequestDto dto) {
    if (dto == null || dto.getCustomerName() == null || dto.getCustomerName().isBlank()) {
      return Response.status(Response.Status.BAD_REQUEST)
          .entity("{\"error\": \"Поле customerName обязательно\"}")
          .build();
    }

    PartsRepository partsRepository = PartsRepository.getInstance();
    boolean partExists = partsRepository.findAll().stream()
        .anyMatch(p -> p.getId().equals(dto.getPartId()));

    if (!partExists) {
      return Response.status(Response.Status.NOT_FOUND)
          .entity("{\"error\": \"Запчасть с id=" + dto.getPartId() + " не найдена\"}")
          .build();
    }

    Order order = new Order();
    order.setCustomerName(dto.getCustomerName());
    order.setPartId(dto.getPartId());

    return Response.status(Response.Status.CREATED)
        .entity(repository.save(order))
        .build();
  }

  @DELETE
  @Path("/{id}")
  public Response deleteOrder(@PathParam("id") Long id) {
    if (!repository.deleteById(id)) {
      return Response.status(Response.Status.NOT_FOUND)
          .entity("{\"error\": \"Заказ с id=" + id + " не найден\"}")
          .build();
    }
    return Response.ok()
        .entity("{\"message\": \"Заказ с id=" + id + " удалён\"}")
        .build();
  }
}