package org.example.view;

import org.example.model.Seleccion;

import java.sql.SQLOutput;
import java.util.List;
import java.util.Scanner;

public class ConsolaView {

    private final Scanner sc = new Scanner(System.in);

    // Este método solo imprime el menú y devuelve el número que elige el usuario
    public int mostrarMenuYPedirOpcion() {
        System.out.println("\n---BIENVENIDO AL SIMULADOR DEL MUNDIAL----------");
        System.out.println("-------Elige una de las opciones------");
        System.out.println("1. Ver participantes");
        System.out.println("2. Simular Un Partido");
        System.out.println("3. Añadir Selección");
        System.out.println("4. Borrar Selección");
        System.out.println("5. Modificar Selección");
        System.out.println("6. Buscar Selección (Estadisticas)");
        System.out.println("7. Historial de Campeones");
        System.out.println("8. Consultar Mundial 2026 (API)");
        System.out.println("9. Salir");
        System.out.print("Elige una opción: ");

        int opcion = sc.nextInt();
        sc.nextLine(); // Limpio el buffer del intro

        return opcion;
    }

    // Un método genérico por si el controlador quiere imprimir algo por pantalla
    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
    public String pedirCodigo(){
        System.out.println("Introduce el codigo ISO De una selección,( EJ:ESP)");
        return sc.nextLine().toUpperCase();
    }
    public void pedirDatosModificacion(Seleccion s){
        System.out.println("\n Modificando seleccion " +s.getNombre());
        System.out.println("Dejalo en blanco si no quieres cambiar el nombre");
        System.out.println("nuevo nombre (actual:" + s.getNombre()+")");
        String nuevoNombre=sc.nextLine();
        if(!nuevoNombre.trim().isEmpty()){
            s.setNombre(nuevoNombre);
        }
        System.out.println("Nuevo nivel de potencia (Actual: " +s.getNivel()+")");
        String nuevoNivel=sc.nextLine();
        if(!nuevoNivel.trim().isEmpty()){
            s.setNivel(Integer.parseInt(nuevoNivel));
        }
    }
    public Seleccion pedirDatosNuevaSeleccion(){
        System.out.println("----AÑADIR NUEVA SELECCIÓN----");
        System.out.println("Introduce el codigo ISO de la seleccion");
        String iso=sc.nextLine().toUpperCase();
        System.out.println("Introduce el nombre del pais");
        String nombre=sc.nextLine();
        System.out.println("Introduce el nivel de potencia de la selección");
        int nivel=sc.nextInt();
        sc.nextLine();
        return new Seleccion(iso,nombre,nivel);
    }
    public void mostrarSelecciones(java.util.List<Seleccion> selecciones) {
        if (selecciones.isEmpty()) {
            System.out.println("No hay selecciones registradas en la base de datos.");
        } else {
            for (Seleccion s : selecciones) {
                System.out.println(s.toString());
            }
            System.out.println("--------------------------------");
        }
    }
    public void mostrarFichaSeleccion(Seleccion s){
        System.out.println("\n FICHA TÉCNICA: " + s.getNombre().toUpperCase() + " (" + s.getCodigo() + ")");
        System.out.println("-- --------------------------------------");
        System.out.println(" Nivel de Potencia : " + s.getNivel());
        System.out.println("Mundiales Ganados : " + s.getMundialesGanados());
        System.out.println("Puntos en Torneo  : " + s.getPuntos());
        System.out.println("Goles a Favor     : " + s.getGolesFavor());
        System.out.println("Goles en Contra   : " + s.getGolesContra());
        System.out.println("----------------------------------------");
    }
    public void mostrarCampeones(List<Seleccion> campeones){
        System.out.println("----HISTORIAL DE CAMPEONES----");
        if(campeones.isEmpty()){
            System.out.println("Aun no hay ningún equipo con mundiales");

        }else{
            System.out.println("País\t\t\tTítulos");
            System.out.println("--------------------------------");
            for (Seleccion c : campeones) {
                System.out.printf("%-20s %d Mundial(es)\n" + c.getNombre(), c.getMundialesGanados());
            }
            System.out.println("--------------------------------");
        }
    }
        }

