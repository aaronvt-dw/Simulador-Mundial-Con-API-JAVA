package org.example.controller;

import org.example.model.ApiMundial;
import org.example.model.Partido;
import org.example.model.Seleccion;
import org.example.model.SeleccionDAO;
import org.example.view.ConsolaView;

public class SimuladorController {
    private ConsolaView vista;

    public SimuladorController(ConsolaView vista) {
        this.vista = vista;
    }

    public void iniciar() {
        int opcion;
        do {
            opcion = vista.mostrarMenuYPedirOpcion();
            switch (opcion) {
                case 1 -> listaSelecciones();
                case 2 -> simularMundial();
                case 3 -> añadirSeleccion();
                case 4 -> borrarSeleccion();
                case 5 -> modificarSeleccion();
                case 6 -> buscarSeleccion();
                case 7 -> historialCampeones();
                case 8 -> consultarApiReal();
                case 9 -> vista.mostrarMensaje("Hasta pronto!");
                default -> vista.mostrarMensaje("Opción no valida");

            }
        } while (opcion != 9);
    }

    private void borrarSeleccion() {
        vista.mostrarMensaje("----BORRAR SELECCION----");
        String codigoBorrar = vista.pedirCodigo();

        SeleccionDAO dao = new SeleccionDAO();
        if (dao.borrar(codigoBorrar)) {
            vista.mostrarMensaje(" Seleccion Borrada con exito");

        } else {
            vista.mostrarMensaje("No se ha podido borrar, Comprueba el codigo");
        }
    }

    private void modificarSeleccion() {
        vista.mostrarMensaje("----MODIFICAR SELECCIÓN");
        String codigoModificar = vista.pedirCodigo();
        SeleccionDAO dao = new SeleccionDAO();
        Seleccion actual = dao.obtenerPorCodigo(codigoModificar);
        if (actual != null) {
            vista.pedirDatosModificacion(actual);
            if (dao.actualizar(actual)) {
                vista.mostrarMensaje("Seleccion Actualizada con exito");
            } else {
                vista.mostrarMensaje("Error al cambiar los datos");
            }
        } else {
            vista.mostrarMensaje("No se encontro ninguna seleccion con " + codigoModificar);
        }

    }

    private void añadirSeleccion() {
        Seleccion nueva = vista.pedirDatosNuevaSeleccion();
        SeleccionDAO dao = new SeleccionDAO();
        boolean exito = dao.insertar(nueva);
        if (exito) {
            vista.mostrarMensaje("Seleccion añadida con exito");
        } else {
            vista.mostrarMensaje("Error al añadir la seleccion");
        }
    }

    private void listaSelecciones() {
        vista.mostrarMensaje("----LISTA DE PARTICIPANTES----");
        SeleccionDAO dao = new SeleccionDAO();
        var lista = dao.obtenerTodas();
        vista.mostrarSelecciones(lista);
    }

    private void simularMundial() {
        vista.mostrarMensaje("---SIMULADOR DE PARTIDOS----");
        SeleccionDAO dao = new SeleccionDAO();
        var participantes = dao.obtenerTodas();
        if (participantes.size() < 2) {
            vista.mostrarMensaje("Necesitas al menos dos equipos para poder simular");
            return;
        }
        Seleccion equipo1 = participantes.get(0);
        Seleccion equipo2 = participantes.get(1);
        Partido granFinal = new Partido(equipo1, equipo2);
        narrarPartido(granFinal);
    }

    private void narrarPartido(Partido partido) {
        try {
            vista.mostrarMensaje("\n COMIENZA EL PARTIDO: " + partido.getLocal().getNombre() + " vs " + partido.getVisitante().getNombre());
            Thread.sleep(2500); // Pausa de 2.5 segundos

            vista.mostrarMensaje(" Minuto 45: Nos vamos al Descanso, El partido está reñido, mucha tensión en el centro del campo Veremos que nos depara la segunda parte ");
            Thread.sleep(3000);

            vista.mostrarMensaje(" Minuto 90: ¡Ultimos Segundos de juego!");
            Thread.sleep(3000); // Pausa de 3 segundos antes del resultado final

            // Aquí ya llamamos a la lógica matemática que programaste
            partido.simular();

            vista.mostrarMensaje(" ¡FINAL! Resultado: " + partido.toString());
            Thread.sleep(1000);

        } catch (InterruptedException e) {
            System.err.println("Error en la pausa de la simulación.");
        }
    }
    private void buscarSeleccion(){
        vista.mostrarMensaje("----BUSCAR SELECCION----");
        String codigo=vista.pedirCodigo();
        SeleccionDAO dao=new SeleccionDAO();
        Seleccion s=dao.obtenerPorCodigo(codigo);
        if(s!=null){
            vista.mostrarFichaSeleccion(s);
        }else{
            vista.mostrarMensaje("Error no se Encontró ninguna seleccion con codigo: " + codigo);
        }
    }
    private void historialCampeones(){
        SeleccionDAO dao=new SeleccionDAO();
        var listaCompleta = dao.obtenerTodas();
        //lambdas y streams
        var campeones = listaCompleta.stream()
                .filter(seleccion -> seleccion.getMundialesGanados() > 0)
                .sorted((s1, s2) -> Integer.compare(s2.getMundialesGanados(), s1.getMundialesGanados()))
                .toList();

        // Le pasamos la lista ya filtrada a la vista para que la pinte
        vista.mostrarCampeones(campeones);
    }


    private void consultarApiReal() {
        vista.mostrarMensaje("\n Conectando con los servidores del Mundial 2026...");

        ApiMundial api = new ApiMundial();
        var partidos = api.obtenerPartidosMundial();

        if (partidos != null) {
            vista.mostrarMensaje("\n---  RESULTADOS Y CALENDARIO OFICIAL ---");

            SeleccionDAO dao = new SeleccionDAO();
            var equiposBD = dao.obtenerTodas();
            int contadorNuevos = 0;

            for (var partido : partidos) {
                // Filtramos un poco: Si el partido ya ha terminado, mostramos los goles
                if ("TRUE".equals(partido.getTerminado())) {
                    vista.mostrarMensaje(" FINALIZADO: " + partido.getLocal() + " " + partido.getGolesLocal() + " - " + partido.getGolesVisitante() + " " + partido.getVisitante());
                } else {
                    vista.mostrarMensaje(" PENDIENTE: " + partido.getLocal() + " vs " + partido.getVisitante());
                }

                // --- COMPROBACIÓN EQUIPO LOCAL ---
                if (esPaisReal(partido.getLocal())) {
                    String isoLocal = generarIsoAutomático(partido.getLocal());

                    // Comprobamos si ya existe el nombre O si ya existe ese código ISO
                    boolean existeLocal = equiposBD.stream().anyMatch(e ->
                            e.getNombre().equalsIgnoreCase(partido.getLocal()) ||
                                    e.getCodigo().equalsIgnoreCase(isoLocal)
                    );

                    if (!existeLocal) {
                        Seleccion nueva = new Seleccion(isoLocal, partido.getLocal(), 80);
                        if (dao.insertar(nueva)) {
                            equiposBD.add(nueva);
                            contadorNuevos++;
                            System.out.println("📥 [Auto-Import] Añadido nuevo Participante: " + partido.getLocal() + " (" + isoLocal + ")");
                        }
                    }
                }

                // --- COMPROBACIÓN EQUIPO VISITANTE ---
                if (esPaisReal(partido.getVisitante())) {
                    String isoVisitante = generarIsoAutomático(partido.getVisitante());

                    // Comprobamos si ya existe el nombre O si ya existe ese código ISO
                    boolean existeVisitante = equiposBD.stream().anyMatch(e ->
                            e.getNombre().equalsIgnoreCase(partido.getVisitante()) ||
                                    e.getCodigo().equalsIgnoreCase(isoVisitante)
                    );

                    if (!existeVisitante) {
                        Seleccion nueva = new Seleccion(isoVisitante, partido.getVisitante(), 75);
                        if (dao.insertar(nueva)) {
                            equiposBD.add(nueva);
                            contadorNuevos++;
                            System.out.println("📥 [Auto-Import] Añadido nuevo participante: " + partido.getVisitante() + " (" + isoVisitante + ")");
                        }
                    }
                }
            } // Fin del bucle for

            vista.mostrarMensaje("------------------------------------------");
            vista.mostrarMensaje("🔄 Sincronización completada. Se han importado " + contadorNuevos + " selecciones nuevas a tu MySQL.");
        } else {
            vista.mostrarMensaje(" Hubo un fallo al traducir los datos de la API.");
        }
    }
    private boolean esPaisReal(String nombre) {
        if (nombre == null || nombre.isEmpty()) return false;

        // Si contiene palabras clave de las clasificaciones, NO es un país real todavía
        return !nombre.contains("Winner") &&
                !nombre.contains("Runner-up") &&
                !nombre.contains("Group") &&
                !nombre.contains("Loser") &&
                !nombre.contains("3rd");
    }

    // Genera un código de 3 letras basado en el nombre (Ej: Australia -> AUS)
    private String generarIsoAutomático(String nombre) {
        if (nombre.length() >= 3) {
            return nombre.substring(0, 3).toUpperCase();
        }
        return nombre.toUpperCase(); // Por si acaso el nombre tiene menos de 3 letras
    }
}
