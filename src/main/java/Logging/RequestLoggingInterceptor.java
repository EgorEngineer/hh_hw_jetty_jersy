package Logging;

import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.container.ResourceInfo;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.UriInfo;
import jakarta.ws.rs.ext.Provider;
import jakarta.ws.rs.ext.ReaderInterceptor;
import jakarta.ws.rs.ext.ReaderInterceptorContext;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Provider
public class RequestLoggingInterceptor implements ReaderInterceptor {

  private static final DateTimeFormatter FORMATTER =
      DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

  @Context
  private UriInfo uriInfo;

  @Context
  private ResourceInfo resourceInfo;

  @Override
  public Object aroundReadFrom(ReaderInterceptorContext context)
      throws IOException, WebApplicationException {

      InputStream originalStream = context.getInputStream();
      byte[] bodyBytes = originalStream.readAllBytes();
      String body = new String(bodyBytes, StandardCharsets.UTF_8);

      String timestamp = LocalDateTime.now().format(FORMATTER);
      String method = resourceInfo.getResourceMethod().getAnnotations()[0]
          .annotationType().getSimpleName();
      String endpoint = uriInfo.getRequestUri().getPath();

      System.out.println("Date: " + timestamp + " Method: " + method + " Endpoint: " + endpoint);
      System.out.println("Body : " + (body.isBlank() ? "<empty>" : body));

      context.setInputStream(new ByteArrayInputStream(bodyBytes));
      return context.proceed();
  }
}