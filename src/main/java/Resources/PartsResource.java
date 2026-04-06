package Resources;

import models.Part;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@Path("/parts")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PartsResource {

  private static final List<Part> PARTS = new CopyOnWriteArrayList<>(List.of(
      new Part(1L, "Масляный фильтр", "Bosch", "Фильтры", 650.00, 120),
      new Part(2L, "Тормозные колодки передние", "TRW", "Тормоза", 2400.00, 45),
      new Part(3L, "Комплект свечей зажигания", "NGK", "Зажигание", 1800.00, 80),
      new Part(4L, "Воздушный фильтр", "Mann", "Фильтры", 900.00, 95),
      new Part(5L, "Ремень ГРМ", "Gates", "Двигатель", 3200.00, 30)
  ));

  private static final AtomicLong ID_COUNTER = new AtomicLong(6L);

  @GET
  public Response getAllParts(@QueryParam("category") String category) {
    if (category != null && !category.isBlank()) {
      List<Part> filtered = PARTS.stream()
          .filter(p -> p.getCategory().equalsIgnoreCase(category))
          .toList();
      return Response.ok(filtered).build();
    }
    return Response.ok(new ArrayList<>(PARTS)).build();
  }

  @POST
  public Response addPart(Part part) {
    if (part == null || part.getName() == null || part.getName().isBlank()) {
      return Response.status(Response.Status.BAD_REQUEST)
          .entity("{\"error\": \"Поле name обязательно!\"}")
          .build();
    }
    part.setId(ID_COUNTER.getAndIncrement());
    PARTS.add(part);
    return Response.status(Response.Status.CREATED).entity(part).build();
  }
}