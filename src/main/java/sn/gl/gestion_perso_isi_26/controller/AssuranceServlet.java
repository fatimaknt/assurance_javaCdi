package sn.gl.gestion_perso_isi_26.controller;

import jakarta.inject.Inject;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import sn.gl.gestion_perso_isi_26.entity.Assurance;
import sn.gl.gestion_perso_isi_26.entity.TypeAssurance;
import sn.gl.gestion_perso_isi_26.repository.IAssuranceRepository;
import sn.gl.gestion_perso_isi_26.repository.ICrud;
import sn.gl.gestion_perso_isi_26.repository.ITypeAssuranceRepository;
import sn.gl.gestion_perso_isi_26.repository.implement.AssuranceRepository;
import sn.gl.gestion_perso_isi_26.repository.implement.TypeAssuranceRepository;

import java.io.IOException;
import java.util.List;

@WebServlet(name="assurance", value = "/assurance")
public class AssuranceServlet extends HttpServlet {

//    private ICrud<Assurance> assuranceRepository;
//   private ICrud<TypeAssurance> typeAssuranceRepository;
//
//    @Override
//    public void init() throws ServletException {
//        this.assuranceRepository= new AssuranceRepository();
//        this.typeAssuranceRepository = new TypeAssuranceRepository();
//    }
    //Plus besoin de new ...
@Inject
private AssuranceRepository assuranceRepository;

    @Inject
    private TypeAssuranceRepository typeAssuranceRepository;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String action = req.getParameter("action")!= null ? req.getParameter("action") : "";
        RequestDispatcher requestDispatcher;
        List<TypeAssurance> typeAssurances;
        int id;
        switch (action){
            case "add":
                typeAssurances = this.typeAssuranceRepository.findAll();
                req.setAttribute("types",typeAssurances);
                requestDispatcher =  req.getRequestDispatcher("assurance/add.jsp");
                requestDispatcher.forward(req,resp);
                break ;
            case  "editAssurance":
                typeAssurances = this.typeAssuranceRepository.findAll();
                req.setAttribute("types",typeAssurances);
                 id = Integer.parseInt(req.getParameter("id").trim());
                Assurance assurance= assuranceRepository.findById(id);
                req.setAttribute("assurance",assurance);
                requestDispatcher =  req.getRequestDispatcher("assurance/edit.jsp");
                requestDispatcher.forward(req,resp);
                 break;
                 case "deleteAssurance":
                      id = Integer.parseInt(req.getParameter("id").trim());
                     assuranceRepository.delete(id);
                     resp.sendRedirect("?action=");
                break;

            default:
                List<Assurance> assurances = assuranceRepository.findAll();
                req.setAttribute("assurances", assurances);
                 requestDispatcher =  req.getRequestDispatcher("assurance/list.jsp");
                requestDispatcher.forward(req,resp);
                //System.out.println("GL G2");
        }
        System.out.println(action);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action")!= null ? req.getParameter("action") : "";
        Assurance assurance;
        switch (action){
            case "updateAssurance":
                assurance = assuranceRepository.findById(Integer.parseInt(req.getParameter("id").trim()));
                assurance.setNomClient(req.getParameter("nom"));
                assurance.setNumero(req.getParameter("numero"));
                assurance.setMontant(Double.parseDouble(req.getParameter("montant").trim()));
                assurance.setTypeAssurance(typeAssuranceRepository.findById(Integer.parseInt(req.getParameter("type_id").trim())));
                assuranceRepository.update(assurance);
                resp.sendRedirect(req.getContextPath() + "/assurance");
//                resp.sendRedirect("?action=");
                break;
            default:
                assurance = new Assurance();
                assurance.setNomClient(req.getParameter("nom"));
                assurance.setNumero(req.getParameter("numero"));
                assurance.setMontant(Double.parseDouble(req.getParameter("montant").trim()));
                assurance.setTypeAssurance(typeAssuranceRepository.findById(Integer.parseInt(req.getParameter("type_id").trim())));
                assuranceRepository.insert(assurance);
                resp.sendRedirect(req.getContextPath() + "/assurance");
                //resp.sendRedirect("?action=");
        }
    }
}
