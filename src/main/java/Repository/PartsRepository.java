package Repository;

import models.Part;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

public class PartsRepository {

  private static final PartsRepository INSTANCE = new PartsRepository();

  private final List<Part> parts = new CopyOnWriteArrayList<>();
  private final AtomicLong idCounter = new AtomicLong(6L);
  private PartsRepository() {}

  public static PartsRepository getInstance() {
    return INSTANCE;
  }

  public List<Part> findAll() {
    return new ArrayList<>(parts);
  }

  public List<Part> findByCategory(String category) {
    return parts.stream()
        .filter(p -> p.getCategory().equalsIgnoreCase(category))
        .toList();
  }

  public Optional<Part> findByName(String name) {
    return parts.stream()
        .filter(p -> p.getName().equalsIgnoreCase(name))
        .findFirst();
  }

  public Part save(Part part) {
    part.setId(idCounter.getAndIncrement());
    parts.add(part);
    return part;
  }

  public boolean deleteById(Long id) {
    return parts.removeIf(p -> p.getId().equals(id));
  }
}