package com.techglobal.controller;

import com.techglobal.dao.ClienteDAO;
import com.techglobal.dao.mongo.ClienteMongoDAO;
import com.techglobal.dao.mysql.ClienteMySQLDAO;
import com.techglobal.dao.txt.ClienteTxtDAO;
import com.techglobal.model.Cliente;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/cliente")
public class ClienteServlet extends HttpServlet {

    // ── Factory ──────────────────────────────────────────

    private ClienteDAO getDAO(String fuente) {
        if (fuente == null) return new ClienteMySQLDAO();
        switch (fuente.toUpperCase()) {
            case "TXT":   return new ClienteTxtDAO();
            case "MONGO": return new ClienteMongoDAO();
            default:      return new ClienteMySQLDAO();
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
                    req.getRequestDispatcher("/clientes/form.jsp").forward(req, resp);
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
            req.getRequestDispatcher("/clientes/lista.jsp").forward(req, resp);
        }
    }

    // ── POST ─────────────────────────────────────────────

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String modo   = req.getParameter("modo");
        String fuente = req.getParameter("fuente");

        Cliente c = new Cliente(
            req.getParameter("ruc"),
            req.getParameter("razonSocial"),
            req.getParameter("fechaRegistro"),
            req.getParameter("idRubro"),
            fuente
        );

        try {
            ClienteDAO dao = getDAO(fuente);
            if ("editar".equals(modo)) {
                dao.actualizar(c);
            } else {
                dao.insertar(c);
            }
            resp.sendRedirect(req.getContextPath() + "/cliente?action=listar");
        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            req.setAttribute("modo", modo);
            req.setAttribute("cliente", c);
            req.getRequestDispatcher("/clientes/form.jsp").forward(req, resp);
        }
    }

    // ── Acciones privadas ────────────────────────────────

    private void accionListar(HttpServletRequest req, HttpServletResponse resp)
            throws Exception {
        List<Cliente> lista = new ArrayList<>();
        lista.addAll(new ClienteTxtDAO().listar());
        lista.addAll(new ClienteMongoDAO().listar());
        lista.addAll(new ClienteMySQLDAO().listar());
        req.setAttribute("clientes", lista);
        req.getRequestDispatcher("/clientes/lista.jsp").forward(req, resp);
    }

    private void accionEditar(HttpServletRequest req, HttpServletResponse resp)
            throws Exception {
        String ruc    = req.getParameter("ruc");
        String fuente = req.getParameter("fuente");
        Cliente c = getDAO(fuente).buscarPorRuc(ruc);
        req.setAttribute("cliente", c);
        req.setAttribute("modo", "editar");
        req.getRequestDispatcher("/clientes/form.jsp").forward(req, resp);
    }

    private void accionEliminar(HttpServletRequest req, HttpServletResponse resp)
            throws Exception {
        String ruc    = req.getParameter("ruc");
        String fuente = req.getParameter("fuente");
        getDAO(fuente).eliminar(ruc);
        resp.sendRedirect(req.getContextPath() + "/cliente?action=listar");
    }
}
