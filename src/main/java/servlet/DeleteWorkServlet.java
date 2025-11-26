package servlet;

import dao.FarmerWorkDAOImpl;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/deleteWork")
public class DeleteWorkServlet extends HttpServlet {
    protected void doGet(jakarta.servlet.http.HttpServletRequest req, jakarta.servlet.http.HttpServletResponse resp) throws IOException {
        String idStr = req.getParameter("id");
        if (idStr != null) {
            int id = Integer.parseInt(idStr);
            new FarmerWorkDAOImpl().deleteWork(id);
        }
        resp.sendRedirect(req.getContextPath() + "/list-work.jsp");
    }
}
