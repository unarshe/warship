import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

import com.example.lab.SafeMessage;

public class DebugServlet extends HttpServlet {

  private static final ObjectInputFilter FILTER =
    ObjectInputFilter.Config.createFilter(
        "maxdepth=3;maxrefs=20;maxbytes=4096;" +
        "java.base/*;" +
        "com.example.lab.SafeMessage;" +
        "!*"
        );

  @Override
  protected void doPost(
      HttpServletRequest request,
      HttpServletResponse response
      ) throws ServletException, IOException {
    if (!"application/x-java-serialized-object"
        .equals(request.getContentType())) {
      response.sendError(415, "Unsupported content type");
      return;
        }

    try (ObjectInputStream input =
        new ObjectInputStream(request.getInputStream())) {
      input.setObjectInputFilter(FILTER);

      Object value = input.readObject();

      if (!(value instanceof SafeMessage message)) {
        response.sendError(400, "Unexpected object type");
        return;
      }

      response.setContentType("text/plain;charset=UTF-8");
      response.getWriter().println(
          "Received message: " + message.getText()
      );
    } catch (ClassNotFoundException | java.io.InvalidClassException e) {
      response.sendError(400, "Rejected serialized object");
    }
  }
}

