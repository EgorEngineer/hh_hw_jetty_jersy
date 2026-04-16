import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.servlet.ServletContextHandler;
import org.eclipse.jetty.servlet.ServletHolder;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.servlet.ServletContainer;
import Repository.DataInitializer;

public class Main {

  public static void main(String[] args) throws Exception {
    DataInitializer.initParts();
    DataInitializer.initOrders();
    Server server = new Server(8080);

    ResourceConfig config = new ResourceConfig();
    config.register(Resources.PartsResource.class);
    config.register(Resources.OrdersResource.class);
    config.register(Logging.RequestLoggingInterceptor.class);

    ServletContextHandler context = new ServletContextHandler(ServletContextHandler.NO_SESSIONS);
    context.setContextPath("/");

    ServletHolder jerseyServlet = new ServletHolder(new ServletContainer(config));
    jerseyServlet.setInitOrder(0);
    context.addServlet(jerseyServlet, "/api/*");

    server.setHandler(context);
    server.start();

    System.out.println("Server started on http://localhost:8080");
    server.join();
  }
}