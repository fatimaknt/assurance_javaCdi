package sn.gl.gestion_perso_isi_26.controller;

import jakarta.inject.Inject;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import sn.gl.gestion_perso_isi_26.entity.TypeAssurance;
import sn.gl.gestion_perso_isi_26.repository.ITypeAssuranceRepository;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "type", value = "/types")
public class TypeServlet extends HttpServlet {

    // ✅ Injecter le repository avec CDI
    @Inject
    private ITypeAssuranceRepository typeAssuranceRepository;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action") != null ? req.getParameter("action") : "";
        RequestDispatcher requestDispatcher;
        int id;

        try {
            switch (action) {
                case "add":
                    requestDispatcher = req.getRequestDispatcher("type/add.jsp");
                    requestDispatcher.forward(req, resp);
                    break;

                case "edit":
                    id = Integer.parseInt(req.getParameter("id").trim());
                    TypeAssurance type = typeAssuranceRepository.findById(id);
                    req.setAttribute("type", type);
                    requestDispatcher = req.getRequestDispatcher("type/edit.jsp");
                    requestDispatcher.forward(req, resp);
                    break;

                case "delete":
                    id = Integer.parseInt(req.getParameter("id").trim());
                    typeAssuranceRepository.delete(id);
                    // ✅ Rediriger vers la liste des types
                    resp.sendRedirect(req.getContextPath() + "/types");
                    break;

                default:
                    List<TypeAssurance> typeAssurances = typeAssuranceRepository.findAll();
                    req.setAttribute("types", typeAssurances);
                    requestDispatcher = req.getRequestDispatcher("type/list.jsp");
                    requestDispatcher.forward(req, resp);
                    break;
            }
        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/types");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action") != null ? req.getParameter("action") : "";
        TypeAssurance typeAssurance;

        try {
            switch (action) {
                case "updateType":
                    typeAssurance = typeAssuranceRepository.findById(
                            Integer.parseInt(req.getParameter("id").trim())
                    );
                    typeAssurance.setLibelle(req.getParameter("libelle").trim());
                    typeAssuranceRepository.update(typeAssurance);
                    // ✅ Rediriger vers la liste des types
                    resp.sendRedirect(req.getContextPath() + "/types");
                    break;

                default: // addType
                    typeAssurance = new TypeAssurance();
                    typeAssurance.setLibelle(req.getParameter("libelle"));
                    typeAssuranceRepository.insert(typeAssurance);
                    // ✅ Rediriger vers la liste des types
                    resp.sendRedirect(req.getContextPath() + "/types");
                    break;
            }
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/types");
        }
    }
}