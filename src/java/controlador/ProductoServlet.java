/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import modelo.*;
import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;
import java.util.List;
import javax.servlet.annotation.WebServlet;

@WebServlet("/ProductoServlet")
public class ProductoServlet extends HttpServlet {

    ProductoDAO dao = new ProductoDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String accion = req.getParameter("accion");

        if (accion == null) accion = "listar";

        switch (accion) {

            case "listar":
                List<Producto> lista = dao.listar();
                req.setAttribute("lista", lista);
                req.getRequestDispatcher("listar.jsp").forward(req, res);
                break;

            case "eliminar":
                int id = Integer.parseInt(req.getParameter("id"));
                dao.eliminar(id);
                res.sendRedirect("ProductoServlet?accion=listar");
                break;

            case "editar":
                int idEditar = Integer.parseInt(req.getParameter("id"));
                Producto prod = dao.obtenerPorId(idEditar);
                req.setAttribute("producto", prod);
                req.getRequestDispatcher("editar.jsp").forward(req, res);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String accion = req.getParameter("accion");

        if ("actualizar".equals(accion)) {

            int id = Integer.parseInt(req.getParameter("id"));
            String nombre = req.getParameter("nombre");
            String categoria = req.getParameter("categoria");
           
            Producto p = new Producto();
            p.setId(id);
            p.setNombre(nombre);
            p.setCategoria(categoria);

            dao.actualizar(p);

        } else {
            // INSERTAR
            String nombre = req.getParameter("nombre");
            String categoria = req.getParameter("categoria");

            Producto p = new Producto();
            p.setNombre(nombre);
            p.setCategoria(categoria);

            dao.insertar(p);
        }

        res.sendRedirect("ProductoServlet?accion=listar");
    }
}