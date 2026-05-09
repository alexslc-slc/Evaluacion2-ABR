package com.techglobal.controller;

import com.techglobal.dao.RubroDAO;
import com.techglobal.dao.mongo.RubroMongoDAO;
import com.techglobal.dao.mysql.RubroMySQLDAO;
import com.techglobal.dao.txt.RubroTxtDAO;
import com.techglobal.model.Rubro;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/rubro")
public class RubroServlet extends HttpServlet {

    // ── Factory ──────────────────────────────────────────

    private RubroDAO getDAO(String fuente) {
        if (fuente == null) return new RubroMySQLDAO();
        switch (fuente.toUpperCase()) {
            case "TXT":   return new RubroTxtDAO();
            case "MONGO": return new RubroMongoDAO();
            default:      return new RubroMySQLDAO();
        }
    }

    // ── GET ──────────────────────────────────────────────

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if (action == null) action = "listar";

        try {
            switch (action) {
                case "listar":
                    accionListar(req, resp);
                    break;
                case "nuevo":
                    req.setAttribute("modo", "nuevo");
                    req.getRequestDispatcher("/rubros/form.jsp").forward(req, resp);
                    break;
                case "editar":
                    accionEditar(req, resp);
                    break;
                case "eliminar":
                    accionEliminar(req, resp);
                    break;
                default:
                    accionListar(req, resp);
            }
        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/rubros/lista.jsp").forward(req, resp);
        }
    }

    // ── POST ─────────────────────────────────────────────

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String modo   = req.getParameter("modo");
        String fuente = req.getParameter("fuente");

        Rubro r = new Rubro(
            req.getParameter("idRubro"),
            req.getParameter("descripcion"),
            req.getParameter("sector"),
            req.getParameter("nivelRiesgo"),
            fuente
        );

        try {
            RubroDAO dao = getDAO(fuente);
            if ("editar".equals(modo)) {
                dao.actualizar(r);
            } else {
                dao.insertar(r);
            }
            resp.sendRedirect(req.getContextPath() + "/rubro?action=listar");
        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            req.setAttribute("modo", modo);
            req.setAttribute("rubro", r);
            req.getRequestDispatcher("/rubros/form.jsp").forward(req, resp);
        }
    }

    // ── Acciones privadas ────────────────────────────────

    private void accionListar(HttpServletRequest req, HttpServletResponse resp)
            throws Exception {
        List<Rubro> lista = new ArrayList<>();
        lista.addAll(new RubroTxtDAO().listar());
        lista.addAll(new RubroMongoDAO().listar());
        lista.addAll(new RubroMySQLDAO().listar());
        req.setAttribute("rubros", lista);
        req.getRequestDispatcher("/rubros/lista.jsp").forward(req, resp);
    }

    private void accionEditar(HttpServletRequest req, HttpServletResponse resp)
            throws Exception {
        String idRubro = req.getParameter("idRubro");
        String fuente  = req.getParameter("fuente");
        Rubro r = getDAO(fuente).buscarPorId(idRubro);
        req.setAttribute("rubro", r);
        req.setAttribute("modo", "editar");
        req.getRequestDispatcher("/rubros/form.jsp").forward(req, resp);
    }

    private void accionEliminar(HttpServletRequest req, HttpServletResponse resp)
            throws Exception {
        String idRubro = req.getParameter("idRubro");
        String fuente  = req.getParameter("fuente");
        getDAO(fuente).eliminar(idRubro);
        resp.sendRedirect(req.getContextPath() + "/rubro?action=listar");
    }
}
