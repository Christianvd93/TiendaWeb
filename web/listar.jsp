<%-- 
    Document   : listar
    Created on : 6/05/2026, 10:36:14?a. m.
    Author     : Intel
--%>

<%@ page import="java.util.*, modelo.Producto" %>

<a href="insertar.jsp">Nuevo Producto</a>

<table border="4">
<tr>
    <th>ID</th>
    <th>Nombre</th>
    <th>Categoria</th>
    <th>Acciones</th>
</tr>

<%
List<Producto> lista = (List<Producto>) request.getAttribute("lista");

for(Producto p : lista) {
%>
<tr>
    <td><%= p.getId() %></td>
    <td><%= p.getNombre() %></td>
    <td><%= p.getCategoria() %></td>
    <td>
        <a href="ProductoServlet?accion=eliminar&id=<%=p.getId()%>">Eliminar</a>
    </td>
</tr>
<% } %>

</table>