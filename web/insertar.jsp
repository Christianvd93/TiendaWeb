<%-- 
    Document   : insertar
    Created on : 6/05/2026, 10:35:38 a. m.
    Author     : Intel
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<form action="ProductoServlet" method="post">
    Nombre: <input type="text" name="nombre"><br>
    Categoria: <input type="text" name="categoria"><br>
    <input type="submit" value="Guardar">
</form>