package servlet;

import dao.FarmerWorkDAOImpl;
import model.FarmerWork;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/editWork")
public class EditWorkServlet extends HttpServlet {

    // show edit form
    protected void doGet(jakarta.servlet.http.HttpServletRequest req, jakarta.servlet.http.HttpServletResponse resp)
            throws ServletException, IOException {
        String idStr = req.getParameter("id");
        if (idStr != null) {
            int id = Integer.parseInt(idStr);
            FarmerWork fw = new FarmerWorkDAOImpl().getWorkById(id);
            req.setAttribute("work", fw);
            req.getRequestDispatcher("edit-work.jsp").forward(req, resp);
        } else {
            resp.sendRedirect(req.getContextPath() + "/list-work.jsp");
        }
    }

    // handle update
    protected void doPost(jakarta.servlet.http.HttpServletRequest req, jakarta.servlet.http.HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        FarmerWork fw = new FarmerWork();
        fw.setId(Integer.parseInt(req.getParameter("id")));
        fw.setTitle(req.getParameter("title"));
        fw.setDescription(req.getParameter("description"));
        fw.setDate(req.getParameter("date"));
        fw.setStatus(req.getParameter("status"));
        new FarmerWorkDAOImpl().updateWork(fw);
        resp.sendRedirect(req.getContextPath() + "/list-work.jsp");
    }
}
