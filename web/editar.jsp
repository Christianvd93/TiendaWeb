<%-- 
    Document   : editar
    Created on : 6/05/2026, 10:34:50?a. m.
    Author     : Intel
--%>

<%@ page import="modelo.Producto" %>

<%
Producto p = (Producto) request.getAttribute("producto");
%>

<h2>Editar Producto</h2>

<form action="ProductoServlet" method="post">
    <input type="hidden" name="accion" value="actualizar">

    <input type="hidden" name="id" value="<%= p.getId() %>">

    Nombre:
    <input type="text" name="nombre" value="<%= p.getNombre() %>"><br>

    Categoria:
    <input type="text" name="categoria" value="<%= p.getCategoria() %>"><br>

    <input type="submit" value="Actualizar">
</form>