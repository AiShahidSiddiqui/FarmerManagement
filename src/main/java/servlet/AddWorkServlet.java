package servlet;

import dao.FarmerWorkDAOImpl;
import jakarta.servlet.http.HttpServlet;
import model.FarmerWork;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;

import java.io.IOException;

@WebServlet("/addWork")
public class AddWorkServlet extends HttpServlet {
    protected void doPost(jakarta.servlet.http.HttpServletRequest req, jakarta.servlet.http.HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String title = req.getParameter("title");
        String description = req.getParameter("description");
        String date = req.getParameter("date");
        String status = req.getParameter("status");
        if (status == null || status.isEmpty()) status = "Pending";

        FarmerWork fw = new FarmerWork();
        fw.setTitle(title);
        fw.setDescription(description);
        fw.setDate(date);
        fw.setStatus(status);

        boolean ok = new FarmerWorkDAOImpl().addWork(fw);
        if (ok) resp.sendRedirect(req.getContextPath() + "/list-work.jsp");
        else {
            req.setAttribute("error", "Add failed");
            req.getRequestDispatcher("add-work.jsp").forward(req, resp);
        }
    }
}
