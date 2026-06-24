package org.example;

import org.example.controller.ConexionDB;
import org.example.controller.SimuladorController;
import org.example.view.ConsolaView;
import java.sql.Connection;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        System.out.println("probando conexion");
        try{
        Connection conexion= ConexionDB.obtenerConexion();
            System.out.println("Conexion Establecida");
        }catch (Exception e){
            System.out.println("ERROR EN LA CONEXION " + e.getMessage());
        }
        ConsolaView vista=new ConsolaView();
        SimuladorController controlador=new SimuladorController(vista);
        controlador.iniciar();

    }
    }
 