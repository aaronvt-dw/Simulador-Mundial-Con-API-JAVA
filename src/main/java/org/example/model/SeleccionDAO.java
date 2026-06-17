package org.example.model;

import org.example.controller.ConexionDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SeleccionDAO {
    public List<Seleccion> obtenerTodas(){
        List<Seleccion> lista=new ArrayList<>();
        String sql="SELECT * FROM selecciones ORDER BY nombre ASC";

        //obtener de base de datos
        try(Connection conn= ConexionDB.obtenerConexion();
            PreparedStatement ps=conn.prepareStatement(sql)){
            ResultSet rs= ps.executeQuery();

            while(rs.next()){
                lista.add(mapearSeleccion(rs));
            }

        }catch (SQLException e){
            System.err.println("ERROR" + e.getMessage());

        }
        return lista;
    }
    public Seleccion obtenerPorCodigo(String codigo){
        String sql="SELECT * FROM selecciones WHERE codigo_iso=?";
        try(Connection conn= ConexionDB.obtenerConexion();
            PreparedStatement ps=conn.prepareStatement(sql)){
        ps.setString(1,codigo);
        try(ResultSet rs= ps.executeQuery()){
            if(rs.next()){
                return mapearSeleccion(rs);
            }
        }
        } catch (SQLException e){
            System.err.println("Error al buscar la seleccion " + e.getMessage());
        }
        return null;
    }
    public boolean insertar(Seleccion s){
        String sql="INSERT INTO selecciones(codigo_iso,nombre,nivel_potencia) VALUES(?,?,?)";
        try(Connection conn=ConexionDB.obtenerConexion();
        PreparedStatement ps=conn.prepareStatement(sql)){
            ps.setString(1,s.getCodigo());
            ps.setString(2,s.getNombre());
            ps.setInt(3,s.getNivel());
            return ps.executeUpdate()>0;
        }catch (SQLException e){
            System.err.println("error al insertar la seleccion " + e.getMessage());
        }
        return false;
    }
    public boolean actualizar(Seleccion s) {
        String sql = "UPDATE selecciones SET nombre = ?, nivel_potencia = ?, puntos = ?, " +
                "goles_favor = ?, goles_contra = ?, mundiales_ganados = ? WHERE codigo_iso = ?";

        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, s.getNombre());
            ps.setInt(2, s.getNivel());
            ps.setInt(3, s.getPuntos());
            ps.setInt(4, s.getGolesFavor());
            ps.setInt(5, s.getGolesContra());
            ps.setInt(6, s.getMundialesGanados());
            ps.setString(7, s.getCodigo()); // El WHERE va al final

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar: " + e.getMessage());
            return false;
        }
    }

    // 5. BORRAR (Opción 4 del menú)
    public boolean borrar(String iso) {
        String sql = "DELETE FROM selecciones WHERE codigo_iso = ?";

        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, iso);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al borrar: " + e.getMessage());
            return false;
        }
    }
    // --- MÉTODO PRIVADO DE APOYO para no repetir codigo ---
    private Seleccion mapearSeleccion(ResultSet rs) throws SQLException{
        Seleccion s=new Seleccion(
                rs.getString("codigo_iso"),
                rs.getString("nombre"),
                rs.getInt("nivel_potencia")
        );
        s.sumarPuntos(rs.getInt("puntos"));
        s.sumarGolesFavor(rs.getInt("goles_favor"));
        s.sumarGolesContra(rs.getInt("goles_contra"));
        for(int i = 0; i < rs.getInt("mundiales_ganados"); i++){
            s.SumarMundial();
        }
        return s;
    }
}


