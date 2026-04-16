package Resources;

import Repository.PartsRepository;
import models.Part;
import models.PartRequestDto;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/parts")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PartsResource {

  private final PartsRepository repository = PartsRepository.getInstance();

  @GET
  public Response getAllParts(@QueryParam("category") String category) {
    if (category != null && !category.isBlank()) {
      List<Part> filtered = repository.findByCategory(category);
      return Response.ok(filtered).build();
    }
    return Response.ok(repository.findAll()).build();
  }

  @POST
  public Response addPart(PartRequestDto dto) {
    if (dto == null || dto.getName() == null || dto.getName().isBlank()) {
      return Response.status(Response.Status.BAD_REQUEST)
          .entity("{\"error\": \"Поле name обязательно\"}")
          .build();
    }

    if (repository.findByName(dto.getName()).isPresent()) {
      return Response.status(Response.Status.CONFLICT)
          .entity("{\"error\": \"Запчасть с таким названием уже существует\"}")
          .build();
    }

    Part part = new Part(null, dto.getName(), null, null, dto.getPrice(), 0);
    return Response.status(Response.Status.CREATED)
        .entity(repository.save(part))
        .build();
  }

  @DELETE
  @Path("/{id}")
  public Response deletePart(@PathParam("id") Long id) {
    if (!repository.deleteById(id)) {
      return Response.status(Response.Status.NOT_FOUND)
          .entity("{\"error\": \"Запчасть с id=" + id + " не найдена\"}")
          .build();
    }
    return Response.ok()
        .entity("{\"message\": \"Запчасть с id=" + id + " удалена\"}")
        .build();
  }
}