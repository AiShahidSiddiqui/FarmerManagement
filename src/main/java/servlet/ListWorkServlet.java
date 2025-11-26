package servlet;

import dao.FarmerWorkDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/listWork")
public class ListWorkServlet extends HttpServlet {
    protected void doGet(jakarta.servlet.http.HttpServletRequest req, jakarta.servlet.http.HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("list", new FarmerWorkDAOImpl().getAllWork());
        req.getRequestDispatcher("list-work.jsp").forward(req, resp);
    }
}
