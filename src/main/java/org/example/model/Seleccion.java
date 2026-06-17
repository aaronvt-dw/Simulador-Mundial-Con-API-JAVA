package org.example.model;

public class Seleccion {
    private String codigo_iso;//'ESP'
    private String nombre;
    private int nivel; //del 1 al 100
    private int puntos;
    private int golesFavor;
    private int golesContra;
    private int mundialesGanados;

    public Seleccion(String codigo_iso, String nombre, int nivel) {
        this.codigo_iso = codigo_iso;
        this.nombre = nombre;
        this.nivel = nivel;
        this.puntos = 0;
        this.golesFavor = 0;
        this.golesContra = 0;
        this.mundialesGanados = 0;
    }

    public String getCodigo() {
        return codigo_iso;
    }

    public void setCodigo(String codigo) {
        this.codigo_iso = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public int getPuntos() {
        return puntos;
    }

    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }

    public int getGolesFavor() {
        return golesFavor;
    }

    public void setGolesFavor(int golesFavor) {
        this.golesFavor = golesFavor;
    }

    public int getGolesContra() {
        return golesContra;
    }

    public void setGolesContra(int golesContra) {
        this.golesContra = golesContra;
    }

    public int getMundialesGanados() {
        return mundialesGanados;
    }

    public void setMundialesGanados(int mundialesGanados) {
        this.mundialesGanados = mundialesGanados;
    }
    public void sumarPuntos(int puntosNuevos){
        this.puntos+=puntosNuevos;
    }
    public void sumarGolesFavor(int goles){
        this.golesFavor+=goles;
    }
    public void sumarGolesContra(int goles){
        this.golesContra+=goles;
    }
    public void SumarMundial(){
        this.mundialesGanados++;
    }

    @Override
    public String toString() {
        return "Seleccion{" +
                "codigo='" + codigo_iso + '\'' +
                ", nombre='" + nombre + '\'' +
                ", nivel=" + nivel +
                ", puntos=" + puntos +
                ", golesFavor=" + golesFavor +
                ", golesContra=" + golesContra +
                ", mundialesGanados=" + mundialesGanados +
                '}';
    }
}
