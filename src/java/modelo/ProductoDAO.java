/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.sql.*;
import java.util.*;

public class ProductoDAO {

    String url = "jdbc:mysql://localhost:3306/tiendaweb";
    String user = "root";
    String pass = "";

    Connection con;

    public Connection conectar() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(url, user, pass);
    }

    // CREATE
    public void insertar(Producto p) {
        try {
            con = conectar();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO producto(nombre, categoria) VALUES (?,?)"
            );
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getCategoria());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // READ
    public List<Producto> listar() {
        List<Producto> lista = new ArrayList<>();

        try {
            con = conectar();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM producto");

            while (rs.next()) {
                Producto p = new Producto();
                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setCategoria(rs.getString("categoria"));
                lista.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    // READ BY ID
    public Producto obtenerPorId(int id) {
        Producto p = new Producto();

        try {
            con = conectar();
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM producto WHERE id=?"
            );
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setCategoria(rs.getString("categoria"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return p;
    }

    // UPDATE
    public void actualizar(Producto p) {
        try {
            con = conectar();
            PreparedStatement ps = con.prepareStatement(
                "UPDATE producto SET nombre=?, categoria=? WHERE id=?"
            );

            ps.setString(1, p.getNombre());
            ps.setString(2, p.getCategoria());
            ps.setInt(3, p.getId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void eliminar(int id) {
        try {
            con = conectar();
            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM producto WHERE id=?"
            );
            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}