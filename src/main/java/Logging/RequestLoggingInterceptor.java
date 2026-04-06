package Logging;

import jakarta.ws.rs.WebApplicationException;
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

  @Override
  public Object aroundReadFrom(ReaderInterceptorContext context)
      throws IOException, WebApplicationException {

    InputStream originalStream = context.getInputStream();
    byte[] bodyBytes = originalStream.readAllBytes();
    String body = new String(bodyBytes, StandardCharsets.UTF_8);

    String timestamp = LocalDateTime.now().format(FORMATTER);
    System.out.printf("[%s] [REQUEST BODY] Content-Type: %s | Body: %s%n",
        timestamp,
        context.getMediaType(),
        body.isBlank() ? "<empty>" : body
    );

    context.setInputStream(new ByteArrayInputStream(bodyBytes));
    return context.proceed();
  }
}